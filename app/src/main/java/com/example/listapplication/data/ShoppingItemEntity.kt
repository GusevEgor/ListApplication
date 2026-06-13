package com.example.listapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.listapplication.domain.ShoppingItem

@Entity(tableName = "shopping_items")
data class ShoppingItemEntity(
    @PrimaryKey val id: Long,
    val name: String,
    val isCompleted: Boolean,
    val position: Int
)

fun ShoppingItemEntity.toDomain(): ShoppingItem = ShoppingItem(
    id = id,
    name = name,
    isCompleted = isCompleted
)

fun ShoppingItem.toEntity(position: Int): ShoppingItemEntity = ShoppingItemEntity(
    id = id,
    name = name,
    isCompleted = isCompleted,
    position = position
)
