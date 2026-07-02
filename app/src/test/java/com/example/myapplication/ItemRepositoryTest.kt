package com.example.myapplication

import com.example.myapplication.data.ItemRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class ItemRepositoryTest {

    private lateinit var repository: ItemRepository

    @Before
    fun setUp() {
        repository = ItemRepository()
    }

    @Test
    fun getItems_returnsSuccessWithData() = runBlocking {
        val result = repository.getItems()
        assertTrue(result.isSuccess)
        val items = result.getOrNull()
        assertTrue(items != null && items.isNotEmpty())
        assertEquals("Majestic Mountain Peaks", items?.get(0)?.title)
    }

    @Test
    fun getItemById_existingId_returnsSuccessWithItem() = runBlocking {
        val result = repository.getItemById("1")
        assertTrue(result.isSuccess)
        val item = result.getOrNull()
        assertEquals("1", item?.id)
        assertEquals("Majestic Mountain Peaks", item?.title)
    }

    @Test
    fun getItemById_nonExistingId_returnsFailure() = runBlocking {
        val result = repository.getItemById("999")
        assertTrue(result.isFailure)
        assertEquals("Item not found", result.exceptionOrNull()?.message)
    }
}
