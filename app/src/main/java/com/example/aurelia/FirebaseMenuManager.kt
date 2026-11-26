package com.example.aurelia

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore

object FirebaseMenuManager {

    private const val TAG = "FirebaseMenuManager"
    private const val COLLECTION_PRODUCTS = "products"

    fun seedInitialProducts(onComplete: (Boolean) -> Unit = {}) {
        val db = FirebaseFirestore.getInstance()

        val sampleProducts = listOf(
            // --- STARTERS (6 products) ---
            Product(
                productId = "starter_1",
                name = "Creamy Tomato Soup",
                description = "Rich, smooth tomato soup garnished with fresh cream and aromatic basil.",
                price = 149.0,
                category = "Starters",
                imageUrl = "ic_dish_pasta",
                isAvailable = true,
                isVeg = true,
                rating = 4.7
            ),
            Product(
                productId = "starter_2",
                name = "Crispy French Fries",
                description = "Golden crispy potato fries seasoned with sea salt and rosemary.",
                price = 129.0,
                category = "Starters",
                imageUrl = "ic_dish_pizza",
                isAvailable = true,
                isVeg = true,
                rating = 4.6
            ),
            Product(
                productId = "starter_3",
                name = "Veg Spring Rolls",
                description = "Crispy fried rolls stuffed with seasoned fresh garden vegetables.",
                price = 179.0,
                category = "Starters",
                imageUrl = "ic_dish_pasta",
                isAvailable = true,
                isVeg = true,
                rating = 4.8
            ),
            Product(
                productId = "starter_4",
                name = "Paneer Tikka",
                description = "Cottage cheese marinated in rich spices and charcoal-grilled in tandoor.",
                price = 249.0,
                category = "Starters",
                imageUrl = "ic_dish_steak",
                isAvailable = true,
                isVeg = true,
                rating = 4.9
            ),
            Product(
                productId = "starter_5",
                name = "Garlic Bread",
                description = "Toasted artisan bread brushed with garlic butter and melted mozzarella.",
                price = 159.0,
                category = "Starters",
                imageUrl = "ic_dish_pizza",
                isAvailable = true,
                isVeg = true,
                rating = 4.7
            ),
            Product(
                productId = "starter_6",
                name = "Bruschetta al Pomodoro",
                description = "Grilled artisan bread topped with diced tomatoes, fresh garlic, basil, and olive oil.",
                price = 199.0,
                category = "Starters",
                imageUrl = "ic_dish_pizza",
                isAvailable = true,
                isVeg = true,
                rating = 4.8
            ),

            // --- MAIN COURSE (6 products) ---
            Product(
                productId = "main_1",
                name = "Alfredo Pasta",
                description = "Fettuccine pasta tossed in rich garlic parmesan cream sauce.",
                price = 299.0,
                category = "Main Course",
                imageUrl = "ic_dish_pasta",
                isAvailable = true,
                isVeg = true,
                rating = 4.9
            ),
            Product(
                productId = "main_2",
                name = "Arrabbiata Pasta",
                description = "Penne pasta in fiery tomato marinara sauce with garlic and chili flakes.",
                price = 279.0,
                category = "Main Course",
                imageUrl = "ic_dish_pasta",
                isAvailable = true,
                isVeg = true,
                rating = 4.7
            ),
            Product(
                productId = "main_3",
                name = "Margherita Pizza",
                description = "Classic sourdough pizza with San Marzano tomatoes, fresh mozzarella, and basil.",
                price = 299.0,
                category = "Main Course",
                imageUrl = "ic_dish_pizza",
                isAvailable = true,
                isVeg = true,
                rating = 4.8
            ),
            Product(
                productId = "main_4",
                name = "Garden Veg Pizza",
                description = "Loaded with bell peppers, black olives, sweet corn, onion, and mozzarella.",
                price = 349.0,
                category = "Main Course",
                imageUrl = "ic_dish_pizza",
                isAvailable = true,
                isVeg = true,
                rating = 4.8
            ),
            Product(
                productId = "main_5",
                name = "Paneer Butter Masala",
                description = "Soft paneer cubes simmered in buttery tomato-cashew velvet gravy.",
                price = 329.0,
                category = "Main Course",
                imageUrl = "ic_dish_steak",
                isAvailable = true,
                isVeg = true,
                rating = 4.9
            ),
            Product(
                productId = "main_6",
                name = "Veg Biryani",
                description = "Aromatic basmati rice layered with fresh veggies and whole spices.",
                price = 249.0,
                category = "Main Course",
                imageUrl = "ic_dish_pasta",
                isAvailable = true,
                isVeg = true,
                rating = 4.6
            ),

            // --- DESSERTS (6 products) ---
            Product(
                productId = "dessert_1",
                name = "Chocolate Lava Cake",
                description = "Warm dark chocolate cake with a rich molten chocolate center.",
                price = 179.0,
                category = "Desserts",
                imageUrl = "ic_dish_cappuccino",
                isAvailable = true,
                isVeg = true,
                rating = 4.9
            ),
            Product(
                productId = "dessert_2",
                name = "New York Cheesecake",
                description = "Classic dense, creamy cheesecake on a buttery graham cracker crust.",
                price = 229.0,
                category = "Desserts",
                imageUrl = "ic_dish_cappuccino",
                isAvailable = true,
                isVeg = true,
                rating = 4.8
            ),
            Product(
                productId = "dessert_3",
                name = "Brownie with Ice Cream",
                description = "Fudgy warm chocolate brownie topped with a scoop of vanilla ice cream.",
                price = 199.0,
                category = "Desserts",
                imageUrl = "ic_dish_cappuccino",
                isAvailable = true,
                isVeg = true,
                rating = 4.9
            ),
            Product(
                productId = "dessert_4",
                name = "Tiramisu",
                description = "Classic Italian coffee-infused ladyfingers layered with mascarpone cream.",
                price = 249.0,
                category = "Desserts",
                imageUrl = "ic_dish_cappuccino",
                isAvailable = true,
                isVeg = true,
                rating = 4.9
            ),
            Product(
                productId = "dessert_5",
                name = "Red Velvet Pastry",
                description = "Layered red velvet sponge with smooth cream cheese frosting.",
                price = 189.0,
                category = "Desserts",
                imageUrl = "ic_dish_cappuccino",
                isAvailable = true,
                isVeg = true,
                rating = 4.7
            ),
            Product(
                productId = "dessert_6",
                name = "Mango Pannacotta",
                description = "Silky Italian cream dessert infused with fresh Alphonso mango puree.",
                price = 219.0,
                category = "Desserts",
                imageUrl = "ic_dish_cappuccino",
                isAvailable = true,
                isVeg = true,
                rating = 4.8
            ),

            // --- BEVERAGES (6 products) ---
            Product(
                productId = "bev_1",
                name = "Cold Coffee",
                description = "Chilled coffee blended with vanilla cream, ice, and dark chocolate drizzle.",
                price = 149.0,
                category = "Beverages",
                imageUrl = "ic_dish_cappuccino",
                isAvailable = true,
                isVeg = true,
                rating = 4.8
            ),
            Product(
                productId = "bev_2",
                name = "Fresh Lime Soda",
                description = "Crispy sparkling soda flavored with squeezed fresh lime juice and mint.",
                price = 99.0,
                category = "Beverages",
                imageUrl = "ic_dish_cappuccino",
                isAvailable = true,
                isVeg = true,
                rating = 4.6
            ),
            Product(
                productId = "bev_3",
                name = "Strawberry Milkshake",
                description = "Creamy thick milkshake blended with fresh ripe strawberries.",
                price = 179.0,
                category = "Beverages",
                imageUrl = "ic_dish_cappuccino",
                isAvailable = true,
                isVeg = true,
                rating = 4.7
            ),
            Product(
                productId = "bev_4",
                name = "Cappuccino",
                description = "Rich espresso topped with velvety steamed milk foam and latte art.",
                price = 129.0,
                category = "Beverages",
                imageUrl = "ic_dish_cappuccino",
                isAvailable = true,
                isVeg = true,
                rating = 4.8
            ),
            Product(
                productId = "bev_5",
                name = "Masala Tea",
                description = "Traditional Indian black tea brewed with ginger, cardamom, and spices.",
                price = 79.0,
                category = "Beverages",
                imageUrl = "ic_dish_cappuccino",
                isAvailable = true,
                isVeg = true,
                rating = 4.7
            ),
            Product(
                productId = "bev_6",
                name = "Blue Lagoon Mocktail",
                description = "Refreshing tropical citrus mocktail with blue curacao syrup and soda.",
                price = 159.0,
                category = "Beverages",
                imageUrl = "ic_dish_cappuccino",
                isAvailable = true,
                isVeg = true,
                rating = 4.9
            )
        )

        db.collection(COLLECTION_PRODUCTS).get().addOnSuccessListener { snapshot ->
            if (snapshot.isEmpty) {
                val batch = db.batch()
                for (product in sampleProducts) {
                    val docRef = db.collection(COLLECTION_PRODUCTS).document(product.productId)
                    batch.set(docRef, product)
                }
                batch.commit().addOnSuccessListener {
                    Log.d(TAG, "Successfully seeded 24 products into Firebase Firestore")
                    onComplete(true)
                }.addOnFailureListener {
                    Log.e(TAG, "Error committing batch products", it)
                    onComplete(false)
                }
            } else {
                onComplete(true)
            }
        }.addOnFailureListener {
            Log.e(TAG, "Error checking Firestore products", it)
            onComplete(false)
        }
    }

    fun fetchProducts(onResult: (List<Product>) -> Unit) {
        val db = FirebaseFirestore.getInstance()
        db.collection(COLLECTION_PRODUCTS).get().addOnSuccessListener { snapshot ->
            val list = snapshot.toObjects(Product::class.java)
            onResult(list)
        }.addOnFailureListener {
            Log.e(TAG, "Error fetching products from Firestore", it)
            onResult(emptyList())
        }
    }
}
