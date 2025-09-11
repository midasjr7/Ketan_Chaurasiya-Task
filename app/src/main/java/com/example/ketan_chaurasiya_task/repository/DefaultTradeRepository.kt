package com.example.ketan_chaurasiya_task.repository

import com.example.ketan_chaurasiya_task.data.UserHolding
import com.example.ketan_chaurasiya_task.remote.PortfolioApi
import com.example.ketan_chaurasiya_task.util.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class DefaultTradeRepository
    @Inject
    constructor(
        val api: PortfolioApi,
    ) : PortfolioRepository {
        override fun getUserPortfolio(): Flow<Result<UserHolding?>> =
            flow {
                try {
                    emit(Result.Loading())
                    val result = api.getPortfolio()
                    if (result.isSuccessful) {
                        emit(Result.Success(result.body()))
                    } else {
                        emit(Result.Error(result.message()))
                    }
                } catch (e: Exception) {
                    emit(Result.Error(e.localizedMessage ?: "No Data"))
                }
            }
    }
