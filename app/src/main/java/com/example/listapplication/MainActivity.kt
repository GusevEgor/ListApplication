package com.example.listapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.listapplication.data.RoomShoppingListRepository
import com.example.listapplication.data.ShoppingListDatabase
import com.example.listapplication.domain.DefaultShoppingListService
import com.example.listapplication.ui.shopping.ShoppingListScreen
import com.example.listapplication.ui.shopping.ShoppingListViewModel
import com.example.listapplication.ui.shopping.ShoppingListViewModelFactory
import com.example.listapplication.ui.theme.ListApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = ShoppingListDatabase.getInstance(applicationContext)
        val repository = RoomShoppingListRepository(database.shoppingItemDao())
        val service = DefaultShoppingListService(repository)
        val viewModelFactory = ShoppingListViewModelFactory(service)

        setContent {
            ListApplicationTheme {
                val shoppingListViewModel: ShoppingListViewModel = viewModel(
                    factory = viewModelFactory
                )
                ShoppingListScreen(
                    items = shoppingListViewModel.items,
                    onAdd = shoppingListViewModel::addItem,
                    onRename = shoppingListViewModel::renameItem,
                    onCompletedChange = shoppingListViewModel::setCompleted,
                    onDelete = shoppingListViewModel::deleteItem
                )
            }
        }
    }
}
