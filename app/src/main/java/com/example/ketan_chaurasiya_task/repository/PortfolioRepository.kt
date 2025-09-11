package com.example.ketan_chaurasiya_task.repository
import com.example.ketan_chaurasiya_task.data.UserHolding
import kotlinx.coroutines.flow.Flow

interface PortfolioRepository {
    fun getUserPortfolio(): Flow<UserHolding?>
}
