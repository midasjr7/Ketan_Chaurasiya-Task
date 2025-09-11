package com.example.ketan_chaurasiya_task.portfolio.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ketan_chaurasiya_task.data.Data
import com.example.ketan_chaurasiya_task.data.PortfolioSummary
import com.example.ketan_chaurasiya_task.data.UserHolding
import com.example.ketan_chaurasiya_task.data.calculatePortfolioSummary
import com.example.ketan_chaurasiya_task.portfolio.ui.PortfolioHoldingScreenState
import com.example.ketan_chaurasiya_task.remote.PortfolioApi
import com.example.ketan_chaurasiya_task.repository.PortfolioRepository
import com.example.ketan_chaurasiya_task.util.Result
import com.example.ketan_chaurasiya_task.util.UIState
import com.example.ketan_chaurasiya_task.util.UIState.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class PortfolioHoldingViewModel @Inject constructor(val portfolioRepo: PortfolioRepository): ViewModel() {


    private val _portfolioHoldingState = MutableStateFlow<PortfolioHoldingScreenState>(
        PortfolioHoldingScreenState())
    val portfolioHoldingState: StateFlow<PortfolioHoldingScreenState> = _portfolioHoldingState

    // SupervisorJob ensures child coroutines are independent
    private val supervisorJob = SupervisorJob()

    // Custom CoroutineExceptionHandler for logging / state updates
    private val errorHandler = CoroutineExceptionHandler { _, throwable ->
        _portfolioHoldingState.value = _portfolioHoldingState.value.copy(
            portfolioHoldingList = Error(  throwable.localizedMessage ?: "Unexpected error"),
        )
    }

    fun getPortFolioList() {
        viewModelScope.launch(supervisorJob+ errorHandler) {
                portfolioRepo.getUserPortfolio().collectLatest { data ->
                    when(data){
                        is Result.Error<*> -> {
                            _portfolioHoldingState.value = _portfolioHoldingState.value.copy(
                                portfolioHoldingList = Error(data.message),
                            )
                        }

                        is Result.Success<*> -> {
                            val userHolding = data.data as UserHolding?
                            userHolding?.let {
                                _portfolioHoldingState.value = _portfolioHoldingState.value.copy(
                                    portfolioHoldingList = Success(userHolding.data.userHolding),
                                    portfolioSummary = userHolding.data.userHolding.calculatePortfolioSummary()
                                )
                            } ?: setError()
                        }

                        is Result.Loading<*> -> {
                            _portfolioHoldingState.value = _portfolioHoldingState.value.copy(
                                portfolioHoldingList = UIState.Loading,
                            )
                        }
                    }

                }
        }
    }

    private fun setError() {
        _portfolioHoldingState.value = _portfolioHoldingState.value.copy(
            portfolioHoldingList = UIState.Error( "Unknown error"),
        )
    }
}