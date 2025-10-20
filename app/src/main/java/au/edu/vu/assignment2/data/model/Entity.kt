package au.edu.vu.assignment2.data.model

import androidx.annotation.DrawableRes

data class Entity(
    val assetType: String,
    val ticker: String,
    val currentPrice: Double,
    val dividendYield: Double,
    val description: String,
    @DrawableRes val imageResId: Int
)
