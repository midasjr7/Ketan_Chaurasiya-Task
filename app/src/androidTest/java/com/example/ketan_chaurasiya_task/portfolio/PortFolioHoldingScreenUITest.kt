package com.example.ketan_chaurasiya_task.portfolio

import android.content.Context
import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.ketan_chaurasiya_task.R
import com.example.ketan_chaurasiya_task.data.Data
import com.example.ketan_chaurasiya_task.data.UserHolding
import com.example.ketan_chaurasiya_task.data.UserHoldingData
import com.example.ketan_chaurasiya_task.portfolio.ui.HoldingScreen
import com.example.ketan_chaurasiya_task.portfolio.viewModel.PortfolioHoldingViewModel
import com.example.ketan_chaurasiya_task.remote.PortfolioApi
import com.example.ketan_chaurasiya_task.repository.DefaultTradeRepository
import com.example.ketan_chaurasiya_task.ui.theme.Ketan_ChaurasiyaTaskTheme
import com.example.ketan_chaurasiya_task.util.Result.Success
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.impl.annotations.MockK
import kotlinx.coroutines.flow.flowOf
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class PortFolioHoldingScreenUITest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @MockK(relaxUnitFun = true, relaxed = true)
    lateinit var mockPortFolioApi: PortfolioApi
    @MockK(relaxUnitFun = true, relaxed = true)
    lateinit var mockRepository: DefaultTradeRepository

    lateinit var mockPortfolioHoldingViewModel: PortfolioHoldingViewModel

    val context: Context = InstrumentationRegistry.getInstrumentation().targetContext

    @Before
    fun setup(){
        MockKAnnotations.init(this)
        val dummyHolding = UserHoldingData(
            symbol = "MAHABANK",
            quantity = 990,
            ltp = 38.05,
            avgPrice = 35.0,
            close = 40.0
        )
        val response = UserHolding(Data(listOf(dummyHolding,dummyHolding.copy(symbol = "UpsStocks", avgPrice = 200.0, quantity = 250, ltp = 400.0, close = 460.0),
            dummyHolding.copy(symbol = "Groww", avgPrice = 100.0, quantity = 150, ltp = 80.0, close = 40.0),
            dummyHolding.copy(symbol = "HDFC", avgPrice = 700.0, quantity = 650, ltp = 800.0, close = 960.0)
        )))
        coEvery {
            mockRepository.getUserPortfolio()
        } returns flowOf(Success(response))


        mockPortfolioHoldingViewModel = PortfolioHoldingViewModel(mockRepository)

        startScreen()
    }

    private fun startScreen() {
        composeTestRule.setContent {
            Ketan_ChaurasiyaTaskTheme {
                HoldingScreen(mockPortfolioHoldingViewModel)
            }
        }
    }

    @Test
    fun renderHoldingScreen(){
        with(composeTestRule){
            onNodeWithTag("loadingBox").assertIsNotDisplayed()
            onNodeWithTag("listScaffold").assertIsDisplayed()
        }
    }

    @Test
    fun renderPortFolioSummary(){
        with(composeTestRule){
            onNodeWithText(context.getString(R.string.profit_and_loss)).performClick()
            onNodeWithText(context.getString(R.string.current_value)).assertIsDisplayed()
        }
    }


}