package com.example.ketan_chaurasiya_task.portfolio.ui

import com.example.ketan_chaurasiya_task.data.PortfolioSummary
import com.example.ketan_chaurasiya_task.util.UIState

data class PortfolioHoldingScreenState(
    val portfolioHoldingList: UIState = UIState.Idle,
    val portfolioSummary: PortfolioSummary = PortfolioSummary(0.0,0.0,0.0,0.0,false)
)
