package com.example.myapplication.data

import kotlinx.coroutines.delay

class ItemRepository {

    // Fallback static mock data
    private val mockItems = listOf(
        Item(
            id = "1",
            title = "Majestic Mountain Peaks",
            description = "Explore the breathtaking views of the highest mountain peaks in the world.",
            details = "The majestic mountain peaks offer an unparalleled experience for adventurers and nature lovers. With snow-capped summits and challenging trails, these mountains have inspired explorers for centuries. Always prepare well for high altitudes and unpredictable weather conditions.",
            imageUrl = "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?w=800&auto=format&fit=crop&q=60"
        ),
        Item(
            id = "2",
            title = "Serene Forest River",
            description = "A peaceful flowing river through a dense, green forest.",
            details = "The serene forest river provides a calming atmosphere away from the bustling city. The gentle sound of water flowing over rocks, coupled with the lush greenery, creates a perfect spot for meditation, fishing, or a quiet picnic with loved ones. It is a habitat for diverse wildlife.",
            imageUrl = "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=800&auto=format&fit=crop&q=60"
        ),
        Item(
            id = "3",
            title = "Vibrant City Skyline",
            description = "The bustling energy of a modern metropolis at sunset.",
            details = "Experience the vibrant city skyline as the sun sets, casting golden hues across modern architectural marvels. The city comes alive with glowing lights, busy streets, and a dynamic nightlife. From high-end dining to street food, the city offers diverse cultural experiences.",
            imageUrl = "https://images.unsplash.com/photo-1477959858617-67f85cf4f1df?w=800&auto=format&fit=crop&q=60"
        ),
        Item(
            id = "4",
            title = "Desert Sand Dunes",
            description = "Vast expanses of golden sand dunes under the clear blue sky.",
            details = "The desert sand dunes present a mesmerizing landscape of wind-sculpted sand. The vast expanses shift and change over time. It is a harsh yet beautiful environment, perfect for thrilling dune bashing, camel rides, and stargazing at night without light pollution.",
            imageUrl = "https://images.unsplash.com/photo-1509316785289-025f5b846b35?w=800&auto=format&fit=crop&q=60"
        ),
        Item(
            id = "5",
            title = "Tropical Beach Paradise",
            description = "Crystal clear waters and white sandy beaches with palm trees.",
            details = "A tropical beach paradise is the ultimate getaway for relaxation. Enjoy the crystal clear waters, soft white sand, and the shade of palm trees. Whether you prefer snorkeling in coral reefs, surfing the waves, or just sunbathing with a good book, this destination has it all.",
            imageUrl = "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=800&auto=format&fit=crop&q=60"
        )
    )

    // Simulating network fetch with a delay
    suspend fun getItems(): Result<List<Item>> {
        delay(500) // Simulate network delay
        return try {
            // Here you would typically fetch from a database or API
            // For now, we auto-mock the missing data as requested by returning our fallback
            Result.success(mockItems)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getItemById(id: String): Result<Item> {
        delay(200)
        return try {
            val item = mockItems.find { it.id == id }
            if (item != null) {
                Result.success(item)
            } else {
                Result.failure(Exception("Item not found"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
