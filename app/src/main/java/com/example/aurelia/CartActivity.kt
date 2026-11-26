package com.example.aurelia

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.text.NumberFormat
import java.util.Locale

class CartActivity : ComponentActivity() {

    private lateinit var containerCartItems: LinearLayout
    private lateinit var layoutEmptyCart: LinearLayout
    private lateinit var tvCartTotalPrice: TextView
    private lateinit var btnCheckout: Button

    private val db = FirebaseFirestore.getInstance()
    private val currencyFormat = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("en-IN"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val btnCartBack = findViewById<ImageView>(R.id.btnCartBack)
        containerCartItems = findViewById(R.id.containerCartItems)
        layoutEmptyCart = findViewById(R.id.layoutEmptyCart)
        tvCartTotalPrice = findViewById(R.id.tvCartTotalPrice)
        btnCheckout = findViewById(R.id.btnCheckout)

        btnCartBack.setOnClickListener {
            finish()
        }

        loadCartItems()

        btnCheckout.setOnClickListener {
            placeOrder()
        }
    }

    private fun loadCartItems() {
        val userId = FirebaseAuth.getInstance().currentUser?.uid ?: "guest"

        db.collection("carts").document(userId).collection("items")
            .get()
            .addOnSuccessListener { snapshot ->
                containerCartItems.removeAllViews()

                if (snapshot.isEmpty) {
                    layoutEmptyCart.visibility = View.VISIBLE
                    tvCartTotalPrice.text = currencyFormat.format(0.0)
                    btnCheckout.isEnabled = false
                } else {
                    layoutEmptyCart.visibility = View.GONE
                    btnCheckout.isEnabled = true

                    var grandTotal = 0.0

                    for (doc in snapshot.documents) {
                        val item = doc.toObject(CartItem::class.java)
                        if (item != null) {
                            val itemTotal = item.price * item.quantity
                            grandTotal += itemTotal

                            val itemView = layoutInflater.inflate(R.layout.item_cart_row, containerCartItems, false)
                            val tvName = itemView.findViewById<TextView>(R.id.tvCartItemName)
                            val tvDetails = itemView.findViewById<TextView>(R.id.tvCartItemDetails)
                            val tvPrice = itemView.findViewById<TextView>(R.id.tvCartItemPrice)
                            val btnRemove = itemView.findViewById<ImageView>(R.id.btnRemoveCartItem)

                            tvName.text = item.name
                            tvDetails.text = "Size: ${item.size} | Qty: ${item.quantity}"
                            tvPrice.text = currencyFormat.format(itemTotal)

                            btnRemove.setOnClickListener {
                                db.collection("carts").document(userId).collection("items")
                                    .document(item.cartItemId)
                                    .delete()
                                    .addOnSuccessListener {
                                        Toast.makeText(this, "${item.name} removed", Toast.LENGTH_SHORT).show()
                                        loadCartItems()
                                    }
                            }

                            containerCartItems.addView(itemView)
                        }
                    }

                    tvCartTotalPrice.text = currencyFormat.format(grandTotal)
                }
            }
            .addOnFailureListener {
                Toast.makeText(this, "Failed to load cart", Toast.LENGTH_SHORT).show()
            }
    }

    private fun placeOrder() {
        val userId = FirebaseAuth.getInstance().currentUser?.uid ?: "guest"

        db.collection("carts").document(userId).collection("items")
            .get()
            .addOnSuccessListener { snapshot ->
                if (snapshot.isEmpty) {
                    Toast.makeText(this, "Your cart is empty", Toast.LENGTH_SHORT).show()
                    return@addOnSuccessListener
                }

                val items = snapshot.documents.mapNotNull { it.toObject(CartItem::class.java) }
                val totalAmount = items.sumOf { it.price * it.quantity }

                val orderData = hashMapOf(
                    "userId" to userId,
                    "items" to items,
                    "totalAmount" to totalAmount,
                    "timestamp" to System.currentTimeMillis(),
                    "status" to "Confirmed"
                )

                db.collection("orders").add(orderData)
                    .addOnSuccessListener {
                        // Clear cart
                        val batch = db.batch()
                        for (doc in snapshot.documents) {
                            batch.delete(doc.reference)
                        }
                        batch.commit().addOnSuccessListener {
                            Toast.makeText(this, "Order Placed Successfully! 🎉", Toast.LENGTH_LONG).show()
                            finish()
                        }
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Failed to place order", Toast.LENGTH_SHORT).show()
                    }
            }
    }
}
