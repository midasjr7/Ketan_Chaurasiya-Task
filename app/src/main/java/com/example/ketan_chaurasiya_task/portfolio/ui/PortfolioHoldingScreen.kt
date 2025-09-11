package com.example.ketan_chaurasiya_task.portfolio.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.ketan_chaurasiya_task.R
import com.example.ketan_chaurasiya_task.data.PortfolioSummary
import com.example.ketan_chaurasiya_task.data.UserHoldingData
import com.example.ketan_chaurasiya_task.data.isProfit
import com.example.ketan_chaurasiya_task.data.totalPnL
import com.example.ketan_chaurasiya_task.portfolio.Utils.format
import com.example.ketan_chaurasiya_task.portfolio.ui.component.PortfolioSummaryBottomCard
import com.example.ketan_chaurasiya_task.portfolio.viewModel.PortfolioHoldingViewModel
import com.example.ketan_chaurasiya_task.util.UIState


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HoldingScreen(
    viewModel: PortfolioHoldingViewModel = hiltViewModel()
) {
    val state by viewModel.portfolioHoldingState.collectAsState()


    LaunchedEffect(Unit) {
        viewModel.getPortFolioList()
    }


    when (state.portfolioHoldingList) {
        is UIState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize().testTag(
                    "loadingBox"
                ),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Color.Blue, modifier = Modifier.size(80.dp))
            }
        }

        is UIState.Success<*> -> {
           val  holdings = (state.portfolioHoldingList as UIState.Success<*>).data as List<UserHoldingData>
            PortfolioHoldingScreenUI(holdings,state.portfolioSummary)
        }

        is UIState.Error -> {
            val message = (state.portfolioHoldingList as UIState.Error).message
            Box(
                modifier = Modifier.fillMaxSize().testTag(
                    "errorBox"
                ),
                contentAlignment = Alignment.Center,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Error: $message", color = Color.Red, modifier = Modifier.testTag(
                        "errorText"
                    ))
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = { viewModel.getPortFolioList() },modifier = Modifier.testTag(
                        "errorButton"
                    )) {
                        Text("Retry")
                    }
                }
            }
        }

        UIState.Idle -> Unit
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Stable
@Composable
fun PortfolioHoldingScreenUI(holdings: List<UserHoldingData>, portfolioSummary: PortfolioSummary) {
    Scaffold(
        modifier = Modifier.testTag(
            "listScaffold"
        ),
        topBar = {
            TopAppBar(
                title = { Text("Portfolio", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { /* sort action */ }) {
                        Icon(imageVector = Icons.Default.AccountCircle, contentDescription = "Sort", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { /* sort action */ }) {
                        Icon(painter = painterResource(R.drawable.swap_vert_24dp), contentDescription = "Sort", tint = Color.White)
                    }
                    IconButton(onClick = { /* search action */ }) {
                        Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF084b83))
            )
        },
        bottomBar = {
            PortfolioSummaryBottomCard(portfolioSummary)
        }
    ) { padding ->
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
        ) {
            TabRow(selectedTabIndex = 1) {
                Tab(selected = false, onClick = { /* positions tab */ }) {
                    Text(stringResource(R.string.positions),fontWeight = FontWeight.W400, modifier = Modifier.padding(16.dp), color = Color.Gray)
                }
                Tab(selected = true, onClick = { /* holdings tab */ }) {
                    Text(stringResource(R.string.holdings),fontWeight = FontWeight.Bold, modifier = Modifier.padding(16.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {
                items(holdings) { holding ->
                    HoldingItem(holding)
                    HorizontalDivider(Modifier, 0.2.dp, Color.LightGray)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun HoldingItem(holding: UserHoldingData) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(holding.symbol, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            Text(text = buildAnnotatedString {
                append(stringResource(R.string.ltp_text))
                append("  ")
                withStyle(SpanStyle(fontWeight = FontWeight.W400, color = Color.Gray, fontSize = 14.sp)){
                    append(stringResource(R.string.rupeeSymbol,holding.ltp.format(2)))
                }

            },fontWeight = FontWeight.W500, fontSize = 10.sp, color = Color.LightGray)

        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(text = buildAnnotatedString {
                append( stringResource(R.string.net_qty))
                withStyle(SpanStyle(fontWeight = FontWeight.Normal, color = Color.Gray, fontSize = 16.sp)){
                    append(holding.quantity.toString())
                }

            },fontWeight = FontWeight.W400, fontSize = 12.sp, color = Color.LightGray)
            val pnlColor = if (holding.isProfit) Color(0xFF4CAF50) else Color(0xFFF44336)
            Text(text = buildAnnotatedString {
                append(stringResource(R.string.p_and_l))
                append("  ")
                withStyle(SpanStyle(fontWeight = FontWeight.W400, color = pnlColor, fontSize = 14.sp)){
                    append(stringResource(R.string.rupeeSymbol,holding.totalPnL.format(2)))
                }

            },fontWeight = FontWeight.W500, fontSize = 10.sp, color = Color.LightGray)

        }
    }
}




