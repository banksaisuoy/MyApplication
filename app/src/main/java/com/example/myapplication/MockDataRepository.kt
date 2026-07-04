package com.example.myapplication

class MockDataRepository {
    fun fetchItems(): List<ItemModel> {
        return (1..10).map {
            ItemModel(
                id = it,
                title = "Item $it",
                description = "Description for item $it"
            )
        }
    }
}