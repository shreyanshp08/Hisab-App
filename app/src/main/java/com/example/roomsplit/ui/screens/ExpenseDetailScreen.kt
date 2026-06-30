package com.example.roomsplit.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.roomsplit.domain.model.ExpenseParticipant
import com.example.roomsplit.ui.components.*
import com.example.roomsplit.ui.theme.NeoColors
import com.example.roomsplit.ui.theme.NeoTypography
import com.example.roomsplit.ui.viewmodels.DashboardViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseDetailScreen(
    expenseId: Long,
    viewModel: DashboardViewModel,
    onBack: () -> Unit
) {
    val isDark = isSystemInDarkTheme()
    val bgColor = if (isDark) NeoColors.DarkBackground else NeoColors.OffWhite
    
    val expenses by viewModel.expenses.collectAsState()
    val members by viewModel.members.collectAsState()
    val expense = expenses.find { it.id == expenseId }
    val participants by (viewModel.getParticipants(expenseId)).collectAsState(initial = emptyList())
    
    val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Expense Details", style = NeoTypography.Headline.copy(fontSize = 24.sp)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = bgColor)
            )
        },
        containerColor = bgColor
    ) { padding ->
        expense?.let { exp ->
            val payerName = members.find { it.id == exp.paidBy }?.name ?: "Unknown"
            
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                NeoSticker(
                    text = getCategoryEmoji(exp.category),
                    modifier = Modifier.size(80.dp),
                    backgroundColor = NeoColors.Yellow
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text(
                    text = exp.title,
                    style = NeoTypography.Headline
                )
                
                Text(
                    text = "₹${exp.amount.toInt()}",
                    style = NeoTypography.Headline.copy(fontSize = 48.sp, color = NeoColors.Purple)
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                NeoCard(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = if (isDark) NeoColors.DarkSurface else Color.White
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        DetailRow("Paid By", payerName)
                        DetailRow("Category", exp.category)
                        DetailRow("Split Type", exp.splitType.name)
                        DetailRow("Date", dateFormat.format(Date(exp.createdAt)))
                        if (!exp.notes.isNullOrEmpty()) {
                            DetailRow("Notes", exp.notes)
                        }
                    }
                }
                
                if (participants.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = "Individual Shares",
                        style = NeoTypography.SubHeadline,
                        modifier = Modifier.align(Alignment.Start)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    NeoCard(
                        modifier = Modifier.fillMaxWidth(),
                        backgroundColor = if (isDark) NeoColors.DarkSurface else Color.White
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            participants.forEach { participant ->
                                val memberName = members.find { it.id == participant.memberId }?.name ?: "Unknown"
                                DetailRow(memberName, "₹${String.format("%.2f", participant.shareAmount)}")
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                NeoButton(
                    text = if (exp.isSettled) "MARK AS PENDING" else "MARK AS SETTLED",
                    onClick = { viewModel.settleExpense(exp.id, !exp.isSettled) },
                    backgroundColor = if (exp.isSettled) NeoColors.Red else NeoColors.Green,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    val isDark = isSystemInDarkTheme()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = NeoTypography.BodyMedium.copy(color = if (isDark) Color.Gray else Color.DarkGray)
        )
        Text(
            text = value,
            style = NeoTypography.BodyBold
        )
    }
}
