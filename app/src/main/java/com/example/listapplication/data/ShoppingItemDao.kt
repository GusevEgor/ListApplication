package com.example.listapplication.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction

@Dao
interface ShoppingItemDao {
    @Query("SELECT * FROM shopping_items ORDER BY position")
    suspend fun getItems(): List<ShoppingItemEntity>

    @Insert
    suspend fun insertItems(items: List<ShoppingItemEntity>)

    @Query("DELETE FROM shopping_items")
    suspend fun deleteAll()

    @Transaction
    suspend fun replaceItems(items: List<ShoppingItemEntity>) {
        deleteAll()
        insertItems(items)
    }
}
