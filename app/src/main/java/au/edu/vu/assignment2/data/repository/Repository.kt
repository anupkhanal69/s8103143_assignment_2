package au.edu.vu.assignment2.data.repository

import au.edu.vu.assignment2.R
import au.edu.vu.assignment2.data.model.Entity

object Repository {

    // Hard-coded list based on your Postman data + images you provided.
    private val ENTITIES: List<Entity> = listOf(
        Entity(
            assetType = "Stock",
            ticker = "AAPL",
            currentPrice = 150.25,
            dividendYield = 0.65,
            description = "Shares of Apple Inc., a leading technology company known for iPhones and other consumer electronics.",
            imageResId = R.drawable.appl
        ),
        Entity(
            assetType = "Bond",
            ticker = "VBMFX",
            currentPrice = 10.75,
            dividendYield = 2.3,
            description = "Vanguard Total Bond Market Index Fund, providing broad exposure to U.S. investment-grade bonds.",
            imageResId = R.drawable.vbmfx
        ),
        Entity(
            assetType = "ETF",
            ticker = "SPY",
            currentPrice = 420.5,
            dividendYield = 1.5,
            description = "SPDR S&P 500 ETF Trust, tracking the performance of the S&P 500 index of large-cap U.S. stocks.",
            imageResId = R.drawable.spy
        ),
        Entity(
            assetType = "Cryptocurrency",
            ticker = "BTC",
            currentPrice = 35000.0,
            dividendYield = 0.0,
            description = "Bitcoin, the world's first and most well-known decentralized digital currency.",
            imageResId = R.drawable.btc
        ),
        Entity(
            assetType = "Real Estate",
            ticker = "VNQ",
            currentPrice = 85.75,
            dividendYield = 3.8,
            description = "Vanguard Real Estate ETF, providing exposure to U.S. real estate investment trusts (REITs).",
            imageResId = R.drawable.vnq
        ),
        Entity(
            assetType = "Commodity",
            ticker = "GLD",
            currentPrice = 170.2,
            dividendYield = 0.0,
            description = "SPDR Gold Shares, an ETF designed to track the price of gold bullion.",
            imageResId = R.drawable.gld
        ),
        Entity(
            assetType = "Mutual Fund",
            ticker = "VFIAX",
            currentPrice = 380.15,
            dividendYield = 1.8,
            description = "Vanguard 500 Index Fund Admiral Shares, a low-cost mutual fund tracking the S&P 500 index.",
            imageResId = R.drawable.vfiax
        )
    )

    fun getEntities(): List<Entity> = ENTITIES

    fun getEntityByTicker(ticker: String): Entity? =
        ENTITIES.firstOrNull { it.ticker.equals(ticker, ignoreCase = true) }
}
