package com.example.ketan_chaurasiya_task.data

import junit.framework.TestCase.assertEquals
import org.junit.Test


class UserHoldingDataTest {

    private val holding = UserHoldingData(
        symbol = "MAHABANK",
        quantity = 990,
        ltp = 38.05,
        avgPrice = 35.0,
        close = 40.0
    )

    @Test
    fun `test current value`() {
        val expected = 990 * 38.05
        assertEquals(expected, holding.currentValue, 0.001)
    }

    @Test
    fun `test investment`() {
        val expected = 990 * 35.0
        assertEquals(expected, holding.investment, 0.001)
    }

    @Test
    fun `test total PnL`() {
        val expected = holding.currentValue - holding.investment
        assertEquals(expected, holding.totalPnL, 0.001)
    }

    @Test
    fun `test todays PnL`() {
        val expected = 990 * (40.0 - 38.05)
        assertEquals(expected, holding.todaysPnL, 0.001)
    }

    @Test
    fun `test profit or loss`() {
        assertEquals(holding.totalPnL >= 0, holding.isProfit)
    }

}