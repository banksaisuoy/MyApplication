package com.example.myapplication

import org.junit.Test
import org.junit.Assert.assertEquals

class MockDataRepositoryTest {
    @Test
    fun verifyMockDataIsGenerated() {
        val repository = MockDataRepository()
        val items = repository.fetchItems()
        assertEquals(10, items.size)
        assertEquals("Item 1", items[0].title)
    }
}