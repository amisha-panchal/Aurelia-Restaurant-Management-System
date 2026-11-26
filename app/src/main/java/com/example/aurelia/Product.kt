
package com.example.aurelia

import java.io.Serializable

data class Product(
    val productId: String = "",
    val name: String = "",
    val description: String = "",
    val price: Double = 0.0,
    val category: String = "",
    val imageUrl: String = "",
    val isAvailable: Boolean = true,
    val isVeg: Boolean = true,
    val rating: Double = 4.8,

    // Small, Medium and Large prices from Firebase
    val sizes: Map<String, Double> = emptyMap()

) : Serializable
