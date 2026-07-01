package com.example.myapplication

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class MockDataTest {

    @Test
    fun testGetItems_returnsNonEmptyList() {
        val items = MockData.getItems()

        assertNotNull("Items list should not be null", items)
        assertEquals("Items list should contain 8 items", 8, items.size)

        val firstItem = items[0]
        assertEquals("First item ID should be 1", 1, firstItem.id)
        assertEquals("First item name should be 'Premium Package'", "Premium Package", firstItem.name)
        assertEquals("First item status should be 'Active'", "Active", firstItem.status)
    }
}
