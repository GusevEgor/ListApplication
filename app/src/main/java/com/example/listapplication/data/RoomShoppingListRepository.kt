package com.example.listapplication.data

import com.example.listapplication.domain.ShoppingItem
import com.example.listapplication.domain.ShoppingListRepository

class RoomShoppingListRepository(
    private val shoppingItemDao: ShoppingItemDao
) : ShoppingListRepository {
    override suspend fun getItems(): List<ShoppingItem> {
        return shoppingItemDao.getItems().map(ShoppingItemEntity::toDomain)
    }

    override suspend fun saveItems(items: List<ShoppingItem>) {
        shoppingItemDao.replaceItems(
            items.mapIndexed { position, item -> item.toEntity(position) }
        )
    }
}
