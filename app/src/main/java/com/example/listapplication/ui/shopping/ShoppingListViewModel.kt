package com.example.listapplication.ui.shopping

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.listapplication.domain.ShoppingItem
import com.example.listapplication.domain.ShoppingListService
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class ShoppingListViewModel(
    private val shoppingListService: ShoppingListService
) : ViewModel() {
    private val operationMutex = Mutex()

    var items by mutableStateOf(emptyList<ShoppingItem>())
        private set

    init {
        updateItems { shoppingListService.getItems() }
    }

    fun addItem(name: String) {
        updateItems { shoppingListService.addItem(name) }
    }

    fun renameItem(id: Long, name: String) {
        updateItems { shoppingListService.renameItem(id, name) }
    }

    fun setCompleted(id: Long, isCompleted: Boolean) {
        updateItems { shoppingListService.setCompleted(id, isCompleted) }
    }

    fun deleteItem(id: Long) {
        updateItems { shoppingListService.deleteItem(id) }
    }

    private fun updateItems(operation: suspend () -> List<ShoppingItem>) {
        viewModelScope.launch {
            operationMutex.withLock {
                items = operation()
            }
        }
    }
}
