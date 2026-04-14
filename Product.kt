package com.example.blinkit.model

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val imageRes: String,
    val category: String,
    val weight: String
)

data class Category(
    val name: String,
    val imageRes: String
)
