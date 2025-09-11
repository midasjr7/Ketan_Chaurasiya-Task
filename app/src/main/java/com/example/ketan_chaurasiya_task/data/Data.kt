package com.example.ketan_chaurasiya_task.data

import com.google.gson.annotations.SerializedName

data class Data(
    @SerializedName("userHolding")
    val userHolding: List<UserHoldingData>,
)
