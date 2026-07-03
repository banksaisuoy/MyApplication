package com.example.myapplication.model

data class Asset(
    val id: String,
    val name: String,
    val symbol: String,
    val price: Double,
    val change24h: Double,
    val imageUrl: String = ""
)
