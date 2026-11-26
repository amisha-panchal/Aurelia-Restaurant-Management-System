
package com.example.aurelia

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.util.UUID

class HomeActivity : ComponentActivity() {

    private var allProducts: List<Product> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val currentUser = FirebaseAuth.getInstance().currentUser

        val tvUserInitial =
            findViewById<TextView>(R.id.tvUserInitial)

        if (currentUser != null) {
            val name = currentUser.displayName

            if (!name.isNullOrEmpty()) {
                tvUserInitial.text = name.take(1).uppercase()
            } else if (!currentUser.email.isNullOrEmpty()) {
                tvUserInitial.text =
                    currentUser.email!!.take(1).uppercase()
            }
        }

        // Load products from Firebase
        FirebaseMenuManager.seedInitialProducts { success ->
            if (success) {
                FirebaseMenuManager.fetchProducts { products ->
                    allProducts = products
                }
            }
        }

        // Main views
        val topBar = findViewById<View>(R.id.topBar)
        val homeScroll = findViewById<View>(R.id.homeScroll)

        // Product cards
        val cardProduct1 = findViewById<View>(R.id.cardProduct1)
        val cardProduct2 = findViewById<View>(R.id.cardProduct2)
        val cardProduct3 = findViewById<View>(R.id.cardProduct3)
        val cardProduct4 = findViewById<View>(R.id.cardProduct4)
        val cardProduct5 = findViewById<View>(R.id.cardProduct5)
        val cardProduct6 = findViewById<View>(R.id.cardProduct6)

        // Category buttons
        val catAll = findViewById<TextView>(R.id.catAll)
        val catStarters = findViewById<TextView>(R.id.catStarters)
        val catMainCourse = findViewById<TextView>(R.id.catMainCourse)
        val catDesserts = findViewById<TextView>(R.id.catDesserts)
        val catBeverages = findViewById<TextView>(R.id.catBeverages)

        // Bottom navigation
        val navCart = findViewById<ImageView>(R.id.navCart)
        val navProfile = findViewById<ImageView>(R.id.navProfile)

        // Entrance animation: top bar
        topBar.alpha = 0f
        topBar.translationY = -40f

        topBar.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(600)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .start()

        // Entrance animation: product list
        homeScroll.alpha = 0f
        homeScroll.translationY = 50f

        homeScroll.animate()
            .alpha(1f)
            .translationY(0f)
            .setStartDelay(200)
            .setDuration(700)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .start()

        // Product 1: Cappuccino
        setupProductCard(
            cardProduct1,
            "bev_4",
            "Cappuccino",
            129.0,
            4.8,
            "Rich espresso topped with velvety steamed milk foam and latte art.",
            "Volume: 160ml",
            "ic_dish_cappuccino"
        )

        // Product 2: Alfredo Pasta
        setupProductCard(
            cardProduct2,
            "main_1",
            "Alfredo Pasta",
            299.0,
            4.9,
            "Fettuccine pasta tossed in rich garlic parmesan cream sauce.",
            "Portion: 350g",
            "ic_dish_pasta"
        )

        // Product 3: Margherita Pizza
        setupProductCard(
            cardProduct3,
            "main_3",
            "Margherita Pizza",
            299.0,
            4.8,
            "Classic pizza with tomato sauce, fresh mozzarella and basil.",
            "Woodfired 10 Inch",
            "ic_dish_pizza"
        )

        // Product 4: Paneer Tikka
        setupProductCard(
            cardProduct4,
            "starter_4",
            "Paneer Tikka",
            249.0,
            4.9,
            "Cottage cheese marinated in rich spices and charcoal-grilled.",
            "Portion: 6 Pieces",
            "ic_dish_steak"
        )

        // Product 5: Chocolate Lava Cake
        setupProductCard(
            cardProduct5,
            "dessert_1",
            "Chocolate Lava Cake",
            179.0,
            4.8,
            "Warm chocolate cake with a rich, molten chocolate centre.",
            "Portion: 1 Piece",
            "ic_dish_lava_cake",
            "ic_dish_pasta"
        )

        // Product 6: Cold Coffee
        setupProductCard(
            cardProduct6,
            "bev_5",
            "Cold Coffee",
            149.0,
            4.7,
            "Chilled creamy coffee blended with milk and ice.",
            "Volume: 250ml",
            "ic_dish_cold_coffee",
            "ic_dish_cappuccino"
        )

        // Category of each card
        val productCategories = listOf(
            "Beverages",
            "Main Course",
            "Main Course",
            "Starters",
            "Desserts",
            "Beverages"
        )

        val row1 = findViewById<View>(R.id.rowProduct1)
        val row2 = findViewById<View>(R.id.rowProduct2)
        val row3 = findViewById<View>(R.id.rowProduct3)

        // Filter products
        fun filterProducts(category: String) {
            val v1 = category == "All" || productCategories[0] == category
            val v2 = category == "All" || productCategories[1] == category
            val v3 = category == "All" || productCategories[2] == category
            val v4 = category == "All" || productCategories[3] == category
            val v5 = category == "All" || productCategories[4] == category
            val v6 = category == "All" || productCategories[5] == category

            cardProduct1.visibility = if (v1) View.VISIBLE else View.GONE
            cardProduct2.visibility = if (v2) View.VISIBLE else View.GONE
            cardProduct3.visibility = if (v3) View.VISIBLE else View.GONE
            cardProduct4.visibility = if (v4) View.VISIBLE else View.GONE
            cardProduct5.visibility = if (v5) View.VISIBLE else View.GONE
            cardProduct6.visibility = if (v6) View.VISIBLE else View.GONE

            row1?.visibility = if (v1 || v2) View.VISIBLE else View.GONE
            row2?.visibility = if (v3 || v4) View.VISIBLE else View.GONE
            row3?.visibility = if (v5 || v6) View.VISIBLE else View.GONE
        }

        // Category button style + filtering
        fun setCategoryActive(
            active: TextView,
            category: String,
            vararg inactiveList: TextView
        ) {
            active.setBackgroundResource(
                R.drawable.bg_category_active
            )
            active.setTextColor(0xFFFFFFFF.toInt())

            inactiveList.forEach { inactive ->
                inactive.setBackgroundResource(
                    R.drawable.bg_category_inactive
                )
                inactive.setTextColor(0xFF4B1727.toInt())
            }

            filterProducts(category)
        }

        // All
        catAll.setOnClickListener {
            setCategoryActive(
                catAll,
                "All",
                catStarters,
                catMainCourse,
                catDesserts,
                catBeverages
            )
        }

        // Starters
        catStarters.setOnClickListener {
            setCategoryActive(
                catStarters,
                "Starters",
                catAll,
                catMainCourse,
                catDesserts,
                catBeverages
            )
        }

        // Main Course
        catMainCourse.setOnClickListener {
            setCategoryActive(
                catMainCourse,
                "Main Course",
                catAll,
                catStarters,
                catDesserts,
                catBeverages
            )
        }

        // Desserts
        catDesserts.setOnClickListener {
            setCategoryActive(
                catDesserts,
                "Desserts",
                catAll,
                catStarters,
                catMainCourse,
                catBeverages
            )
        }

        // Beverages
        catBeverages.setOnClickListener {
            setCategoryActive(
                catBeverages,
                "Beverages",
                catAll,
                catStarters,
                catMainCourse,
                catDesserts
            )
        }

        // Show all products when screen opens
        filterProducts("All")

        // Cart
        navCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        setupAddButton(R.id.btnAddProduct1, "bev_4", "Cappuccino", 129.0)
        setupAddButton(R.id.btnAddProduct2, "main_1", "Alfredo Pasta", 299.0)
        setupAddButton(R.id.btnAddProduct3, "main_3", "Margherita Pizza", 299.0)
        setupAddButton(R.id.btnAddProduct4, "starter_4", "Paneer Tikka", 249.0)
        setupAddButton(R.id.btnAddProduct5, "dessert_1", "Chocolate Lava Cake", 179.0)
        setupAddButton(R.id.btnAddProduct6, "bev_5", "Cold Coffee", 149.0)

        // QR Code Digital Menu
        findViewById<View>(R.id.cardQrMenu)?.setOnClickListener {
            startActivity(Intent(this, QrMenuActivity::class.java))
        }

        // Profile
        navProfile.setOnClickListener {
            Toast.makeText(
                this,
                "User Profile: ${currentUser?.email ?: "Guest"}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun setupAddButton(buttonId: Int, productId: String, productName: String, defaultPrice: Double) {
        findViewById<View>(buttonId)?.setOnClickListener {
            val userId = FirebaseAuth.getInstance().currentUser?.uid ?: "guest"
            val cartItemId = UUID.randomUUID().toString()
            val item = allProducts.find { it.productId == productId }
            val price = item?.price ?: defaultPrice
            val name = item?.name ?: productName

            val cartItem = CartItem(
                cartItemId = cartItemId,
                productId = productId,
                name = name,
                price = price,
                size = "Medium",
                quantity = 1,
                imageUrl = name
            )

            FirebaseFirestore.getInstance()
                .collection("carts")
                .document(userId)
                .collection("items")
                .document(cartItemId)
                .set(cartItem)
                .addOnSuccessListener {
                    Toast.makeText(this, "Added $name to Cart!", Toast.LENGTH_SHORT).show()
                }
        }
    }

    private fun setupProductCard(
        card: View,
        productId: String,
        productName: String,
        defaultPrice: Double,
        defaultRating: Double,
        defaultDescription: String,
        volume: String,
        imageName: String,
        fallbackImageName: String? = null
    ) {
        card.setOnClickListener { clickedView ->

            animateCardClick(clickedView) {

                // Find product from Firebase
                val item = allProducts.find {
                    it.productId == productId
                } ?: allProducts.find {
                    it.name.equals(
                        productName,
                        ignoreCase = true
                    )
                }

                // Find product image
                val imageResource = resources.getIdentifier(
                    imageName,
                    "drawable",
                    packageName
                )

                val fallbackImageResource =
                    fallbackImageName?.let {
                        resources.getIdentifier(
                            it,
                            "drawable",
                            packageName
                        )
                    } ?: 0

                val finalImageResource = when {
                    imageResource != 0 -> imageResource
                    fallbackImageResource != 0 -> fallbackImageResource
                    else -> R.drawable.ic_dish_pasta
                }

                val intent = Intent(
                    this,
                    FoodDetailActivity::class.java
                ).apply {

                    putExtra(
                        "EXTRA_TITLE",
                        item?.name ?: productName
                    )

                    putExtra(
                        "EXTRA_PRICE",
                        "₹ ${item?.price?.toInt() ?: defaultPrice.toInt()}.00"
                    )

                    putExtra(
                        "EXTRA_RATING",
                        "${item?.rating ?: defaultRating}"
                    )

                    putExtra(
                        "EXTRA_DESC",
                        item?.description ?: defaultDescription
                    )

                    putExtra(
                        "EXTRA_VOLUME",
                        volume
                    )

                    putExtra(
                        "EXTRA_IMAGE",
                        finalImageResource
                    )

                    putExtra(
                        "EXTRA_PRODUCT_ID",
                        item?.productId ?: productId
                    )
                }

                startActivity(intent)
            }
        }
    }

    private fun animateCardClick(
        view: View,
        onEnd: () -> Unit
    ) {
        view.animate()
            .scaleX(0.96f)
            .scaleY(0.96f)
            .setDuration(120)
            .withEndAction {
                view.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(120)
                    .withEndAction {
                        onEnd()
                    }
                    .start()
            }
            .start()
    }
}