package com.example.myapplication.data

import com.example.myapplication.model.Asset

class AssetRepository {

    // Auto-mocking missing data for robust fallback
    fun getAssets(): List<Asset> {
        return listOf(
            Asset("1", "Bitcoin", "BTC", 45000.0, 2.5),
            Asset("2", "Ethereum", "ETH", 3200.0, -1.2),
            Asset("3", "Cardano", "ADA", 1.20, 5.0),
            Asset("4", "Solana", "SOL", 105.0, 1.8),
            Asset("5", "Polkadot", "DOT", 20.0, -0.5),
            Asset("6", "Dogecoin", "DOGE", 0.15, 10.0),
            Asset("7", "Chainlink", "LINK", 15.0, 3.2),
            Asset("8", "Litecoin", "LTC", 110.0, 0.5),
            Asset("9", "Polygon", "MATIC", 1.5, -2.0),
            Asset("10", "Stellar", "XLM", 0.2, 1.1)
        )
    }
}
