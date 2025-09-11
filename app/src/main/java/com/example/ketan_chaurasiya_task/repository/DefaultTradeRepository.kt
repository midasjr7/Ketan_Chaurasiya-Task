package com.example.ketan_chaurasiya_task.repository

import com.example.ketan_chaurasiya_task.data.UserHolding
import com.example.ketan_chaurasiya_task.remote.PortfolioApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class DefaultTradeRepository(private val api: PortfolioApi) : PortfolioRepository {
    override fun getUserPortfolio(): Flow<UserHolding?> {
        return flow {
            try {
                emit(api.getPortfolio())
            } catch (e: Exception) {
                emit(null)
            }
        }
    }
}
