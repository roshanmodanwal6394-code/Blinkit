package com.example.blinkit.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.blinkit.model.Category
import com.example.blinkit.model.Product

class MainViewModel : ViewModel() {
    private val _cartItems = mutableStateListOf<Product>()
    val cartItems: List<Product> = _cartItems

    val categories = listOf(
        Category("Vegetables", "https://img.freepik.com/free-photo/fresh-vegetables-with-copy-space_23-2148283454.jpg"),
        Category("Fruits", "https://img.freepik.com/free-photo/vivid-colors-fruits-copy-space_23-2148232230.jpg"),
        Category("Dairy", "https://img.freepik.com/free-photo/dairy-products-assortment-on-white-table_23-2148810614.jpg"),
        Category("Munchies", "https://img.freepik.com/free-photo/top-view-chips-and-popcorn_23-2148232204.jpg")
    )

    val products = listOf(
        Product(1, "Fresh Tomato", 30.0, "https://img.freepik.com/free-photo/tomato-isolated-on-white-background_1232-4503.jpg", "Vegetables", "500g"),
        Product(2, "Banana", 50.0, "https://img.freepik.com/free-photo/bananas-isolated-on-white-background_1232-4493.jpg", "Fruits", "1kg"),
        Product(3, "Amul Milk", 35.0, "https://img.freepik.com/free-photo/milk-carton-isolated-on-white-background_1232-4484.jpg", "Dairy", "500ml"),
        Product(4, "Potato Chips", 20.0, "https://img.freepik.com/free-photo/potato-chips-isolated-on-white-background_1232-4475.jpg", "Munchies", "50g")
    )

    fun addToCart(product: Product) {
        _cartItems.add(product)
    }

    fun removeFromCart(product: Product) {
        _cartItems.remove(product)
    }

    fun clearCart() {
        _cartItems.clear()
    }
}
