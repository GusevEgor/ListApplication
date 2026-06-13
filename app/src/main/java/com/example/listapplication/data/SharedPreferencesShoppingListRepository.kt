package com.example.listapplication.data

import android.content.Context
import com.example.listapplication.domain.ShoppingItem
import com.example.listapplication.domain.ShoppingListRepository
import org.json.JSONArray
import org.json.JSONObject

class SharedPreferencesShoppingListRepository(context: Context) : ShoppingListRepository {
    private val preferences = context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    override fun getItems(): List<ShoppingItem> {
        val storedItems = preferences.getString(KEY_ITEMS, null) ?: return emptyList()

        return runCatching {
            val jsonArray = JSONArray(storedItems)
            buildList {
                repeat(jsonArray.length()) { index ->
                    val item = jsonArray.getJSONObject(index)
                    add(
                        ShoppingItem(
                            id = item.getLong(KEY_ID),
                            name = item.getString(KEY_NAME),
                            isCompleted = item.optBoolean(KEY_IS_COMPLETED)
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    override fun saveItems(items: List<ShoppingItem>) {
        val jsonArray = JSONArray()
        items.forEach { item ->
            jsonArray.put(
                JSONObject()
                    .put(KEY_ID, item.id)
                    .put(KEY_NAME, item.name)
                    .put(KEY_IS_COMPLETED, item.isCompleted)
            )
        }
        preferences.edit().putString(KEY_ITEMS, jsonArray.toString()).apply()
    }

    private companion object {
        const val PREFERENCES_NAME = "shopping_list"
        const val KEY_ITEMS = "items"
        const val KEY_ID = "id"
        const val KEY_NAME = "name"
        const val KEY_IS_COMPLETED = "isCompleted"
    }
}
