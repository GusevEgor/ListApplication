package com.example.listapplication.ui.shopping

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.listapplication.domain.ShoppingListService

class ShoppingListViewModel(
    private val shoppingListService: ShoppingListService
) : ViewModel() {
    var items by mutableStateOf(shoppingListService.getItems())
        private set

    fun addItem(name: String) {
        items = shoppingListService.addItem(name)
    }

    fun renameItem(id: Long, name: String) {
        items = shoppingListService.renameItem(id, name)
    }

    fun setCompleted(id: Long, isCompleted: Boolean) {
        items = shoppingListService.setCompleted(id, isCompleted)
    }

    fun deleteItem(id: Long) {
        items = shoppingListService.deleteItem(id)
    }
}
