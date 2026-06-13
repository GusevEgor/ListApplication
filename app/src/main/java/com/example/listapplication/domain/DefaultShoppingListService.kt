package com.example.listapplication.domain

class DefaultShoppingListService(
    private val repository: ShoppingListRepository
) : ShoppingListService {

    override suspend fun getItems(): List<ShoppingItem> = repository.getItems()

    override suspend fun addItem(name: String): List<ShoppingItem> {
        val normalizedName = name.trim()
        if (normalizedName.isEmpty()) return getItems()

        return updateItems { items ->
            val nextId = (items.maxOfOrNull(ShoppingItem::id) ?: 0L) + 1L
            items + ShoppingItem(id = nextId, name = normalizedName)
        }
    }

    override suspend fun renameItem(id: Long, name: String): List<ShoppingItem> {
        val normalizedName = name.trim()
        if (normalizedName.isEmpty()) return getItems()

        return updateItems { items ->
            items.map { item ->
                if (item.id == id) item.copy(name = normalizedName) else item
            }
        }
    }

    override suspend fun setCompleted(id: Long, isCompleted: Boolean): List<ShoppingItem> {
        return updateItems { items ->
            items.map { item ->
                if (item.id == id) item.copy(isCompleted = isCompleted) else item
            }
        }
    }

    override suspend fun deleteItem(id: Long): List<ShoppingItem> {
        return updateItems { items -> items.filterNot { it.id == id } }
    }

    private suspend fun updateItems(
        transform: (List<ShoppingItem>) -> List<ShoppingItem>
    ): List<ShoppingItem> {
        val updatedItems = transform(repository.getItems())
        repository.saveItems(updatedItems)
        return updatedItems
    }
}
