package com.example.listapplication.domain

interface ShoppingListService {
    fun getItems(): List<ShoppingItem>

    fun addItem(name: String): List<ShoppingItem>

    fun renameItem(id: Long, name: String): List<ShoppingItem>

    fun setCompleted(id: Long, isCompleted: Boolean): List<ShoppingItem>

    fun deleteItem(id: Long): List<ShoppingItem>
}
