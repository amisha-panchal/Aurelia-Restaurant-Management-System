package com.example.aurelia

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import java.text.NumberFormat
import java.util.Locale
import java.util.UUID
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import android.content.Intent

class FoodDetailActivity : ComponentActivity() {

    private var quantity = 1
    private var isFavorite = false

    private var selectedSize = "Medium"
    private var basePrice = 250.0

    private var smallPrice = 0.0
    private var mediumPrice = 0.0
    private var largePrice = 0.0

    private var productId = ""
    private var productTitle = ""

    private lateinit var tvPrice: TextView
    private lateinit var tvQuantity: TextView
    private lateinit var btnBuyNow: Button

    private lateinit var sizeSmall: TextView
    private lateinit var sizeMedium: TextView
    private lateinit var sizeLarge: TextView

    private val currencyFormat =
        NumberFormat.getCurrencyInstance(Locale("en", "IN"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_food_detail)

        // Product details
        productTitle =
            intent.getStringExtra("EXTRA_TITLE") ?: "Cappuccino"

        val priceText =
            intent.getStringExtra("EXTRA_PRICE") ?: "₹ 250.00"

        val rating =
            intent.getStringExtra("EXTRA_RATING") ?: "4.8"

        val description =
            intent.getStringExtra("EXTRA_DESC")
                ?: "A delicious dish prepared by Aurelia's master chefs."

        val volume =
            intent.getStringExtra("EXTRA_VOLUME") ?: "Portion: 1"

        val imageRes = intent.getIntExtra(
            "EXTRA_IMAGE",
            R.drawable.ic_dish_cappuccino
        )

        productId =
            intent.getStringExtra("EXTRA_PRODUCT_ID") ?: ""

        // Bind views
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnFavorite = findViewById<ImageView>(R.id.btnFavorite)
        val btnBag = findViewById<ImageView>(R.id.btnBag)

        val ivDishImage =
            findViewById<ImageView>(R.id.ivDetailDishImage)

        val tvTitle =
            findViewById<TextView>(R.id.tvDetailTitle)

        tvPrice =
            findViewById(R.id.tvDetailPrice)

        val tvRating =
            findViewById<TextView>(R.id.tvDetailRating)

        val tvDescription =
            findViewById<TextView>(R.id.tvDetailDescription)

        val tvVolume =
            findViewById<TextView>(R.id.tvDetailVolume)

        val btnMinus =
            findViewById<TextView>(R.id.btnMinus)

        val btnPlus =
            findViewById<TextView>(R.id.btnPlus)

        tvQuantity =
            findViewById(R.id.tvQuantity)

        btnBuyNow =
            findViewById(R.id.btnBuyNow)

        sizeSmall =
            findViewById(R.id.sizeSmall)

        sizeMedium =
            findViewById(R.id.sizeMedium)

        sizeLarge =
            findViewById(R.id.sizeLarge)

        // Display product information
        tvTitle.text = productTitle
        tvRating.text = rating
        tvDescription.text = description
        tvVolume.text = volume
        ivDishImage.setImageResource(imageRes)

        // Convert price string into number
        basePrice = priceText
            .replace("[^0-9.]".toRegex(), "")
            .toDoubleOrNull() ?: 250.0

        // Default prices while Firebase loads
        setDefaultSizePrices()

        // Select Medium by default
        updateSizeSelection("Medium")
        updatePrice()

        // Load actual prices from Firebase
        loadProductPrices()

        // Back
        btnBack.setOnClickListener {
            finish()
        }

        // Favorite
        btnFavorite.setOnClickListener {
            isFavorite = !isFavorite

            if (isFavorite) {
                btnFavorite.setColorFilter(
                    0xFFFF2B55.toInt()
                )

                Toast.makeText(
                    this,
                    "Added to Favorites!",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                btnFavorite.clearColorFilter()
            }
        }

        // Quantity minus
        btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                tvQuantity.text = quantity.toString()
                updatePrice()
            }
        }

        // Quantity plus
        btnPlus.setOnClickListener {
            quantity++
            tvQuantity.text = quantity.toString()
            updatePrice()
        }

        // Small
        sizeSmall.setOnClickListener {
            updateSizeSelection("Small")
        }

        // Medium
        sizeMedium.setOnClickListener {
            updateSizeSelection("Medium")
        }

        // Large
        sizeLarge.setOnClickListener {
            updateSizeSelection("Large")
        }

        // Add to bag
        btnBag.setOnClickListener {
            val userId = FirebaseAuth.getInstance().currentUser?.uid ?: "guest"
            val cartItemId = UUID.randomUUID().toString()
            val cartItem = CartItem(
                cartItemId = cartItemId,
                productId = productId,
                name = productTitle,
                price = getSelectedPrice(),
                size = selectedSize,
                quantity = quantity,
                imageUrl = productTitle
            )

            FirebaseFirestore.getInstance()
                .collection("carts")
                .document(userId)
                .collection("items")
                .document(cartItemId)
                .set(cartItem)
                .addOnSuccessListener {
                    Toast.makeText(
                        this,
                        "Added $quantity x $productTitle ($selectedSize) to Cart!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
        }

        // Buy Now
        btnBuyNow.setOnClickListener {
            val userId = FirebaseAuth.getInstance().currentUser?.uid ?: "guest"
            val cartItemId = UUID.randomUUID().toString()
            val cartItem = CartItem(
                cartItemId = cartItemId,
                productId = productId,
                name = productTitle,
                price = getSelectedPrice(),
                size = selectedSize,
                quantity = quantity,
                imageUrl = productTitle
            )

            FirebaseFirestore.getInstance()
                .collection("carts")
                .document(userId)
                .collection("items")
                .document(cartItemId)
                .set(cartItem)
                .addOnSuccessListener {
                    startActivity(Intent(this, CartActivity::class.java))
                }
        }
    }

    private fun setDefaultSizePrices() {
        smallPrice = basePrice * 0.75
        mediumPrice = basePrice
        largePrice = basePrice * 1.35
    }

    private fun loadProductPrices() {
        FirebaseMenuManager.fetchProducts { products ->

            val product = products.find {
                it.productId == productId
            } ?: products.find {
                it.name.equals(
                    productTitle,
                    ignoreCase = true
                )
            }

            if (product != null) {
                basePrice = product.price

                val sizes = product.sizes

                smallPrice =
                    sizes["Small"]
                        ?: sizes["small"]
                                ?: basePrice * 0.75

                mediumPrice =
                    sizes["Medium"]
                        ?: sizes["medium"]
                                ?: basePrice

                largePrice =
                    sizes["Large"]
                        ?: sizes["large"]
                                ?: basePrice * 1.35

                updatePrice()
            }
        }
    }

    private fun updateSizeSelection(size: String) {
        selectedSize = size

        val selectedView = when (size) {
            "Small" -> sizeSmall
            "Large" -> sizeLarge
            else -> sizeMedium
        }

        val otherViews = listOf(
            sizeSmall,
            sizeMedium,
            sizeLarge
        ).filter { it != selectedView }

        selectedView.setBackgroundResource(
            R.drawable.bg_pill_option_selected
        )
        selectedView.setTextColor(
            0xFFFFFFFF.toInt()
        )

        otherViews.forEach { view ->
            view.setBackgroundResource(
                R.drawable.bg_pill_option_unselected
            )
            view.setTextColor(
                0xFF4B1727.toInt()
            )
        }

        updatePrice()
    }

    private fun getSelectedPrice(): Double {
        return when (selectedSize) {
            "Small" -> smallPrice
            "Large" -> largePrice
            else -> mediumPrice
        }
    }

    private fun updatePrice() {
        val totalPrice = getSelectedPrice() * quantity

        tvPrice.text = formatPrice(totalPrice)

        btnBuyNow.text =
            "Buy Now  →  ${formatPrice(totalPrice)}"
    }

    private fun formatPrice(price: Double): String {
        return currencyFormat.format(price)
    }
}
