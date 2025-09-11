package com.example.ketan_chaurasiya_task.remote

import com.example.ketan_chaurasiya_task.data.UserHolding
import retrofit2.Response
import retrofit2.http.GET

interface PortfolioApi {
    @GET(".")
    suspend fun getPortfolio(): Response<UserHolding>

    companion object {
        const val Base_Url = "https://35dee773a9ec441e9f38d5fc249406ce.api.mockbin.io/"
    }
}
