package com.example.listapplication.domain

data class ShoppingItem(
    val id: Long,
    val name: String,
    val isCompleted: Boolean = false
)
