package com.example.listapplication.domain

interface ShoppingListRepository {
    fun getItems(): List<ShoppingItem>

    fun saveItems(items: List<ShoppingItem>)
}
