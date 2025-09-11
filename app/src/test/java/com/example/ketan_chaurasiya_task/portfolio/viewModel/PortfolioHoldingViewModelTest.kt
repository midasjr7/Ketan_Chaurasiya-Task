package com.example.ketan_chaurasiya_task.portfolio.viewModel

import com.example.ketan_chaurasiya_task.data.Data
import com.example.ketan_chaurasiya_task.data.UserHolding
import com.example.ketan_chaurasiya_task.data.UserHoldingData
import com.example.ketan_chaurasiya_task.repository.PortfolioRepository
import com.example.ketan_chaurasiya_task.util.Result.*
import com.example.ketan_chaurasiya_task.util.UIState
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class PortfolioHoldingViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: PortfolioRepository
    private lateinit var viewModel: PortfolioHoldingViewModel

    private val dummyHolding = UserHoldingData(
        symbol = "MAHABANK",
        quantity = 990,
        ltp = 38.05,
        avgPrice = 35.0,
        close = 40.0
    )

    @BeforeEach
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        repository = mockk()
        viewModel = PortfolioHoldingViewModel(repository)
    }

    @AfterEach
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `when repository returns success, uiState should be Success`() = runTest {
        // Given
        val response = UserHolding(Data(listOf(dummyHolding)))
        coEvery { repository.getUserPortfolio() } returns flowOf(Success(response))

        // When
        viewModel.getPortFolioList()
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        val state = viewModel.portfolioHoldingState.value.portfolioHoldingList
        assertTrue(state is UIState.Success<*>)
        assertEquals(listOf(dummyHolding), (state as UIState.Success<*>).data)
    }

    @Test
    fun `when repository returns error, uiState should be Error`() = runTest {
        // Given
        coEvery { repository.getUserPortfolio() } returns flowOf(Error("Network error"))

        // When
        viewModel.getPortFolioList()
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        val state = viewModel.portfolioHoldingState.value.portfolioHoldingList
        assertTrue(state is UIState.Error)
        assertEquals("Network error", (state as UIState.Error).message)
    }

    @Test
    fun `when repository returns loading, uiState should be Loading`() = runTest {
        // Given
        coEvery { repository.getUserPortfolio() } returns flowOf(Loading())

        // When
        viewModel.getPortFolioList()
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        val state = viewModel.portfolioHoldingState.value.portfolioHoldingList
        assertTrue(state is UIState.Loading)
    }
}