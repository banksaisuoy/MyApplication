package com.example.myapplication

data class ItemModel(
    val id: Int,
    val name: String,
    val description: String,
    val status: String
)

object MockData {
    fun getItems(): List<ItemModel> {
        return listOf(
            ItemModel(1, "Premium Package", "Includes advanced features and 24/7 support.", "Active"),
            ItemModel(2, "Standard Package", "Basic features for everyday use.", "Pending"),
            ItemModel(3, "Enterprise Solution", "Customized setup for large organizations.", "Active"),
            ItemModel(4, "Starter Kit", "A simple way to get started with our services.", "Inactive"),
            ItemModel(5, "Pro Subscription", "Everything in standard plus premium analytics.", "Active"),
            ItemModel(6, "Developer API Access", "Full access to REST APIs with increased rate limits.", "Active"),
            ItemModel(7, "Cloud Storage Add-on", "Extra 100GB of secure cloud storage.", "Pending"),
            ItemModel(8, "Dedicated Support", "Direct line to our senior engineering team.", "Active")
        )
    }
}
