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
