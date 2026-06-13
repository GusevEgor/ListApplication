package com.example.listapplication.domain

interface ShoppingListRepository {
    suspend fun getItems(): List<ShoppingItem>

    suspend fun saveItems(items: List<ShoppingItem>)
}
