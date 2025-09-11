package com.example.ketan_chaurasiya_task.repository

import com.example.ketan_chaurasiya_task.data.UserHolding
import com.example.ketan_chaurasiya_task.remote.PortfolioApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class DefaultTradeRepository @Inject constructor(val api: PortfolioApi) : PortfolioRepository {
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
