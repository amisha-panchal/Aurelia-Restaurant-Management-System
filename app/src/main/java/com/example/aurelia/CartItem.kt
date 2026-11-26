package com.example.aurelia

import java.io.Serializable

data class CartItem(
    val cartItemId: String = "",
    val productId: String = "",
    val name: String = "",
    val price: Double = 0.0,
    val size: String = "Medium",
    val quantity: Int = 1,
    val imageUrl: String = ""
) : Serializable
