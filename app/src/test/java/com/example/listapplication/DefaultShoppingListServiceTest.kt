package com.example.listapplication

import com.example.listapplication.domain.DefaultShoppingListService
import com.example.listapplication.domain.ShoppingItem
import com.example.listapplication.domain.ShoppingListRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DefaultShoppingListServiceTest {
    private val initialItems = listOf(
        ShoppingItem(id = 1, name = "Молоко"),
        ShoppingItem(id = 2, name = "Хлеб")
    )

    @Test
    fun addTrimsNameUsesNextIdAndPersistsResult() {
        val repository = InMemoryShoppingListRepository(initialItems)
        val service = DefaultShoppingListService(repository)

        val result = service.addItem("  Яблоки  ")

        assertEquals(ShoppingItem(id = 3, name = "Яблоки"), result.last())
        assertEquals(result, repository.getItems())
    }

    @Test
    fun addIgnoresBlankNameWithoutSaving() {
        val repository = InMemoryShoppingListRepository(initialItems)
        val service = DefaultShoppingListService(repository)

        val result = service.addItem("   ")

        assertEquals(initialItems, result)
        assertEquals(0, repository.saveCount)
    }

    @Test
    fun renameChangesOnlySelectedItem() {
        val service = DefaultShoppingListService(
            InMemoryShoppingListRepository(initialItems)
        )

        val result = service.renameItem(2, "  Батон ")

        assertEquals("Молоко", result[0].name)
        assertEquals("Батон", result[1].name)
    }

    @Test
    fun setCompletedChangesSelectedItem() {
        val service = DefaultShoppingListService(
            InMemoryShoppingListRepository(initialItems)
        )

        val result = service.setCompleted(1, true)

        assertTrue(result[0].isCompleted)
        assertFalse(result[1].isCompleted)
    }

    @Test
    fun deleteRemovesSelectedItem() {
        val service = DefaultShoppingListService(
            InMemoryShoppingListRepository(initialItems)
        )

        val result = service.deleteItem(1)

        assertEquals(listOf(ShoppingItem(id = 2, name = "Хлеб")), result)
    }
}

private class InMemoryShoppingListRepository(
    initialItems: List<ShoppingItem> = emptyList()
) : ShoppingListRepository {
    private var items = initialItems

    var saveCount = 0
        private set

    override fun getItems(): List<ShoppingItem> = items

    override fun saveItems(items: List<ShoppingItem>) {
        this.items = items
        saveCount += 1
    }
}
