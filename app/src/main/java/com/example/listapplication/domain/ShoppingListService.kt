package com.example.listapplication.domain

interface ShoppingListService {
    suspend fun getItems(): List<ShoppingItem>

    suspend fun addItem(name: String): List<ShoppingItem>

    suspend fun renameItem(id: Long, name: String): List<ShoppingItem>

    suspend fun setCompleted(id: Long, isCompleted: Boolean): List<ShoppingItem>

    suspend fun deleteItem(id: Long): List<ShoppingItem>
}
