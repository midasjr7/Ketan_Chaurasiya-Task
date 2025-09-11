package com.example.ketan_chaurasiya_task.repository
import com.example.ketan_chaurasiya_task.data.UserHolding
import com.example.ketan_chaurasiya_task.util.Result
import kotlinx.coroutines.flow.Flow

interface PortfolioRepository {
   fun getUserPortfolio(): Flow<Result<UserHolding?>>
}
