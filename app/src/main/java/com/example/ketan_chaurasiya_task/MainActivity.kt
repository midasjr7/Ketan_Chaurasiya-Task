package com.example.ketan_chaurasiya_task

import android.os.Bundle
import android.text.Layout
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key.Companion.Tab
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.ketan_chaurasiya_task.data.UserHolding
import com.example.ketan_chaurasiya_task.data.UserHoldingData
import com.example.ketan_chaurasiya_task.remote.PortfolioApi
import com.example.ketan_chaurasiya_task.ui.theme.Ketan_ChaurasiyaTaskTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.collections.mutableListOf
import kotlin.math.log2

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var api : PortfolioApi

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Ketan_ChaurasiyaTaskTheme {
                // A surface container using the 'background' color from the theme
                var holding by remember { mutableStateOf<List<UserHoldingData>>(emptyList()) }
                LaunchedEffect(Unit) {
                    holding = api.getPortfolio().data.userHolding
                }
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HoldingScreen(holdings = holding)
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HoldingScreen(modifier: Modifier = Modifier,holdings: List<UserHoldingData>) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Portfolio") },
                actions = {
                    IconButton(onClick = { /* sort action */ }) {
                        Icon(Icons.Default.Settings, contentDescription = "Sort")
                    }
                    IconButton(onClick = { /* search action */ }) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)) {

            // Tab Row
            TabRow(selectedTabIndex = 1) {
                Tab(selected = false, onClick = { /* positions tab */ }) {
                    Text("Positions", modifier = Modifier.padding(16.dp))
                }
                Tab(selected = true, onClick = { /* holdings tab */ }) {
                    Text("Holdings", modifier = Modifier.padding(16.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Holdings list
            LazyColumn {
                items(holdings) { holding ->
                    HoldingItem(holding)
                    HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Summary section
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.elevatedCardElevation(4.dp)
            ) {
//                Column(modifier = Modifier.padding(16.dp)) {
//                    SummaryRow("Current value", "₹${currentValue.format(2)}")
//                    SummaryRow("Total investment", "₹${totalInvestment.format(2)}")
//                    SummaryRow("Today's Profit & Loss", "₹${todaysPNL.format(2)}", isLoss = todaysPNL < 0)
//                    SummaryRow("Profit & Loss", "₹${totalPNL.format(2)} (${(totalPNL / totalInvestment * 100).format(2)}%)", isLoss = totalPNL < 0)
//                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Ketan_ChaurasiyaTaskTheme {
        Greeting("Android")
    }
}




@Composable
fun HoldingItem(holding: UserHoldingData) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(holding.symbol, fontWeight = FontWeight.Bold)
            Text("LTP: ₹${holding.ltp.format(2)}")
        }
        Spacer(modifier = Modifier.height(4.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("NET QTY: ${holding.quantity}")
            val pnlColor = if (holding.ltp >= 0) Color(0xFF4CAF50) else Color(0xFFF44336)
            Text("P&L: ₹${holding.ltp.format(2)}", color = pnlColor)
        }
    }
}

@Composable
fun SummaryRow(label: String, value: String, isLoss: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label)
        Text(value, color = if (isLoss) Color(0xFFF44336) else Color(0xFF4CAF50))
    }
}


fun Double.format(digits: Int) = "%,.${digits}f".format(this)