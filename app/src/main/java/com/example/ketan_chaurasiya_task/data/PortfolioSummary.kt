package com.example.ketan_chaurasiya_task.data

data class PortfolioSummary(
    val currentValue: Double,
    val totalInvestment: Double,
    val totalPnL: Double,
    val todaysPnL: Double,
    val isProfit: Boolean
)

fun List<UserHoldingData>.calculatePortfolioSummary(): PortfolioSummary {
    val currentValue = this.sumOf { it.quantity * it.ltp }
    val totalInvestment = this.sumOf { it.quantity * it.avgPrice }
    val totalPnL = currentValue - totalInvestment
    val todaysPnL = this.sumOf { it.quantity * (it.ltp - it.close) }

    return PortfolioSummary(
        currentValue = currentValue,
        totalInvestment = totalInvestment,
        totalPnL = totalPnL,
        todaysPnL = todaysPnL,
        isProfit = totalPnL >= 0
    )
}
