package com.example.shoppinglist.data

data class ShoppingItem(
    val id: Long = System.currentTimeMillis(),
    val name: String,
    val isDone: Boolean = false
)
