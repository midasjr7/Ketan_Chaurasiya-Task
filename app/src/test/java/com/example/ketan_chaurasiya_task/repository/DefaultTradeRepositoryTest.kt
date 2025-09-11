package com.example.ketan_chaurasiya_task.repository

import com.example.ketan_chaurasiya_task.data.Data
import com.example.ketan_chaurasiya_task.data.UserHolding
import com.example.ketan_chaurasiya_task.data.UserHoldingData
import com.example.ketan_chaurasiya_task.remote.PortfolioApi
import com.example.ketan_chaurasiya_task.util.Result.*
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import okhttp3.ResponseBody
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import retrofit2.Response

class DefaultTradeRepositoryTest {
    private val api = mock(PortfolioApi::class.java)
    private val repository = DefaultTradeRepository(api)

    private val dummyHolding = UserHolding(
        data = Data(listOf(
            UserHoldingData(
                symbol = "MAHABANK",
                quantity = 990,
                ltp = 38.05,
                avgPrice = 35.0,
                close = 40.0
            )
        ))
    )

    @Test
    fun `return success portfolio holding response`() = runTest {
        `when`(api.getPortfolio()).thenReturn(Response.success(dummyHolding))


        val results = repository.getUserPortfolio().toList()


        assertEquals(2, results.size)
        assertTrue(results[0] is Loading)
        assertTrue(results[1] is Success)
        assertEquals(dummyHolding, (results[1] as Success).data)
    }

    @Test
    fun `throw error response from server`() = runTest {

        val errorResponse = Response.error<UserHolding>(
            404,
            ResponseBody.create(null, "Not found")
        )
        `when`(api.getPortfolio()).thenReturn(errorResponse)


        val results = repository.getUserPortfolio().toList()

        assertEquals(2, results.size)
        assertTrue(results[0] is Loading)
        assertTrue(results[1] is Error)
    }

    @Test
    fun `throw exception on device`() = runTest {

        `when`(api.getPortfolio()).thenThrow(RuntimeException("Network failure"))


        val results = repository.getUserPortfolio().toList()

        assertEquals(2, results.size) // Loading + Error
        assertTrue(results[0] is Loading)
        assertTrue(results[1] is Error)
        assertEquals("Network failure", (results[1] as Error).message)
    }

}