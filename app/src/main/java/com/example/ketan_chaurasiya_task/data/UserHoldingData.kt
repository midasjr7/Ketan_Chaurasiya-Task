package com.example.ketan_chaurasiya_task.data

import com.google.gson.annotations.SerializedName

data class UserHoldingData(
    @SerializedName("avgPrice")
    val avgPrice: Double,
    @SerializedName("close")
    val close: Double,
    @SerializedName("ltp")
    val ltp: Double,
    @SerializedName("quantity")
    val quantity: Int,
    @SerializedName("symbol")
    val symbol: String,
)


// Current Value
val UserHoldingData.currentValue: Double
    get() = quantity * ltp

// Total Investment
val UserHoldingData.investment: Double
    get() = quantity * avgPrice

// Profit & Loss
val UserHoldingData.totalPnL: Double
    get() = currentValue - investment

// Today’s P&L
val UserHoldingData.todaysPnL: Double
    get() = quantity * (close - ltp)

// Is Profit?
val UserHoldingData.isProfit: Boolean
    get() = totalPnL >= 0
