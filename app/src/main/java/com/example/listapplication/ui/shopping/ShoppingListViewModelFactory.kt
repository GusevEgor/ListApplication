package com.example.listapplication.ui.shopping

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.listapplication.domain.ShoppingListService

class ShoppingListViewModelFactory(
    private val shoppingListService: ShoppingListService
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        require(modelClass.isAssignableFrom(ShoppingListViewModel::class.java))
        return ShoppingListViewModel(shoppingListService) as T
    }
}
