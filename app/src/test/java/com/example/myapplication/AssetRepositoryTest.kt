package com.example.myapplication

import com.example.myapplication.data.AssetRepository
import org.junit.Test
import org.junit.Assert.*

class AssetRepositoryTest {

    @Test
    fun testGetAssets_returnsMockData() {
        val repository = AssetRepository()
        val assets = repository.getAssets()

        assertNotNull(assets)
        assertTrue(assets.isNotEmpty())
        assertEquals("Bitcoin", assets[0].name)
        assertEquals("BTC", assets[0].symbol)
        assertEquals(45000.0, assets[0].price, 0.001)
        assertEquals(10, assets.size)
    }
}
