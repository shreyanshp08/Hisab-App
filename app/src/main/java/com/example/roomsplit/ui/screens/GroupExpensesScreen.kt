package com.example.roomsplit.ui.screens

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.roomsplit.domain.model.Expense
import com.example.roomsplit.ui.components.*
import com.example.roomsplit.ui.theme.NeoColors
import com.example.roomsplit.ui.theme.NeoTypography
import com.example.roomsplit.ui.viewmodels.DashboardViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun GroupExpensesScreen(
    groupId: Long,
    viewModel: DashboardViewModel,
    onAddExpense: () -> Unit,
    onExpenseClick: (Long) -> Unit
) {
    val isDark = isSystemInDarkTheme()
    val expenses by viewModel.expenses.collectAsState()
    
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableIntStateOf(0) }
    val filters = listOf("All", "You Paid", "You Owe", "Settled", "Recent")

    val filteredExpenses = expenses.filter {
        val matchesSearch = it.title.contains(searchQuery, ignoreCase = true) ||
                it.category.contains(searchQuery, ignoreCase = true)
        
        val matchesFilter = when (selectedFilter) {
            1 -> it.paidBy == 1L 
            else -> true
        }
        matchesSearch && matchesFilter
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
            // Summary Header
            NeoCard(
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                backgroundColor = if (isDark) NeoColors.DarkSurface else Color.White,
                shadowColor = if (isDark) Color.White else Color.Black,
                shadowOffset = 6.dp
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Total spent in group",
                        style = NeoTypography.BodyMedium.copy(color = if (isDark) Color.Gray else Color.DarkGray)
                    )
                    Text(
                        text = "₹ ${String.format("%.2f", expenses.sumOf { it.amount })}",
                        style = NeoTypography.Headline.copy(fontSize = 36.sp)
                    )
                }
            }

            // Filters
            ScrollableTabRow(
                selectedTabIndex = selectedFilter,
                containerColor = Color.Transparent,
                edgePadding = 0.dp,
                divider = {},
                indicator = {}
            ) {
                filters.forEachIndexed { index, filter ->
                    Tab(
                        selected = selectedFilter == index,
                        onClick = { selectedFilter = index },
                        text = {
                            NeoSticker(
                                text = filter,
                                backgroundColor = if (selectedFilter == index) NeoColors.Purple else if (isDark) NeoColors.DarkSurface else Color.White,
                                shadowColor = if (selectedFilter == index) Color.Transparent else if (isDark) Color.White else Color.Black
                            )
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Search Bar
            NeoTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = "Search expenses...",
                icon = Icons.Default.Search,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (filteredExpenses.isEmpty()) {
                EmptyExpensesState(onAddExpense)
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(bottom = 100.dp)
                ) {
                    items(filteredExpenses) { expense ->
                        NeoExpenseCard(
                            title = expense.title,
                            amount = "₹ ${String.format("%.0f", expense.amount)}",
                            category = expense.category,
                            date = SimpleDateFormat("dd MMM", Locale.getDefault()).format(Date(expense.createdAt)),
                            onClick = { onExpenseClick(expense.id) }
                        )
                    }
                }
            }
        }

        // FAB
        NeoFloatingButton(
            icon = Icons.Default.Add,
            onClick = onAddExpense,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp)
        )
    }
}

@Composable
fun EmptyExpensesState(onAddExpense: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("💸", fontSize = 64.sp)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            "No expenses yet",
            style = NeoTypography.Headline.copy(fontSize = 24.sp)
        )
        Text(
            "Add your first expense.",
            style = NeoTypography.BodyMedium
        )
        Spacer(modifier = Modifier.height(24.dp))
        NeoButton(
            text = "Add Expense",
            onClick = onAddExpense,
            modifier = Modifier.padding(horizontal = 32.dp)
        )
    }
}
