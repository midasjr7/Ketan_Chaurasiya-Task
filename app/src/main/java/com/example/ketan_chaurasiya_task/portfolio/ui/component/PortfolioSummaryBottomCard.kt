package com.example.ketan_chaurasiya_task.portfolio.ui.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ketan_chaurasiya_task.R
import com.example.ketan_chaurasiya_task.data.PortfolioSummary
import com.example.ketan_chaurasiya_task.portfolio.Utils.format

@Composable
fun PortfolioSummaryBottomCard(summary: PortfolioSummary) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .background(color = Color.White).testTag(
                "portfolioCard"
                ),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp).background(color = Color.White)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(stringResource(R.string.profit_and_loss), fontWeight = FontWeight.W300, fontSize = 14.sp)

                Icon(
                    imageVector = if (expanded) Icons.Default.KeyboardArrowDown else Icons.Default.KeyboardArrowUp,
                    contentDescription = null
                )
            }


            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(top = 12.dp).testTag(
                    "portfolioSummaryBox"
                )) {
                    SummaryRow(stringResource(R.string.current_value),summary.currentValue.format(2))
                    Spacer(modifier = Modifier.height(16.dp))
                    SummaryRow(stringResource(R.string.total_investment), summary.totalInvestment.format(2))
                    Spacer(modifier = Modifier.height(16.dp))
                    SummaryRow(
                        stringResource(R.string.today_pl),
                        summary.todaysPnL.format(2),
                        isLoss = !summary.isProfit
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    SummaryRow(
                        stringResource(R.string.profit_and_loss),
                        summary.totalPnL.format(2),
                        isLoss = !summary.isProfit
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
fun SummaryRow(
    label: String,
    value: String,
    isLoss: Boolean? = null,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(label, color = Color.Gray)
        Text(stringResource(R.string.rupeeSymbol,value),
            color = isLoss?.let {  if (isLoss) Color(0xFFF44336) else Color(0xFF4CAF50)}?: Color.Gray)
    }
}