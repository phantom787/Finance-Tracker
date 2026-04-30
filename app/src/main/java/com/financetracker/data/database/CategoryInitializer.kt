package com.financetracker.data.database

import com.financetracker.data.models.Category

object CategoryInitializer {
    private val DEFAULT_CATEGORIES = listOf(
        Category(name = "Food & Dining", icon = "🍽️", colorHex = "#FF5252"),
        Category(name = "Groceries", icon = "🛒", colorHex = "#4CAF50"),
        Category(name = "Transport", icon = "🚗", colorHex = "#2196F3"),
        Category(name = "Utilities", icon = "💡", colorHex = "#FFC107"),
        Category(name = "Airtime & Data", icon = "📱", colorHex = "#9C27B0"),
        Category(name = "Rent & Housing", icon = "🏠", colorHex = "#795548"),
        Category(name = "Health", icon = "🏥", colorHex = "#E91E63"),
        Category(name = "Education", icon = "📚", colorHex = "#607D8B"),
        Category(name = "Shopping", icon = "🛍️", colorHex = "#FF4081"),
        Category(name = "Entertainment", icon = "🎮", colorHex = "#673AB7"),
        Category(name = "Savings & Investment", icon = "💰", colorHex = "#009688"),
        Category(name = "Income", icon = "💵", colorHex = "#4CAF50"),
        Category(name = "Cash Withdrawal", icon = "🏧", colorHex = "#9E9E9E"),
        Category(name = "Insurance", icon = "🛡️", colorHex = "#607D8B"),
        Category(name = "Debt & Loans", icon = "💳", colorHex = "#F44336"),
        Category(name = "Gifts & Donations", icon = "🎁", colorHex = "#E91E63"),
        Category(name = "Business", icon = "💼", colorHex = "#3F51B5"),
        Category(name = "Salary", icon = "🏦", colorHex = "#2E7D32"),
        Category(name = "Chama", icon = "🤝", colorHex = "#8D6E63"),
        Category(name = "M-Shwari", icon = "💹", colorHex = "#00BFA5"),
        Category(name = "Pochi", icon = "💼", colorHex = "#5C6BC0"),
        Category(name = "Other", icon = "❓", colorHex = "#BDBDBD")
    )

    suspend fun ensureCategories(dao: CategoryDao): Map<String, Long> {
        val existing = dao.getAllCategoriesOnce()
        
        // If some core categories are missing, insert them individually
        val existingNames = existing.map { it.name }.toSet()
        val toInsert = DEFAULT_CATEGORIES.filter { it.name !in existingNames }
        
        if (toInsert.isNotEmpty()) {
            dao.insertAll(toInsert)
        }

        return dao.getAllCategoriesOnce().associate { it.name to it.id }
    }
}
