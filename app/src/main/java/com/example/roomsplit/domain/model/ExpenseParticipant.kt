package com.example.roomsplit.domain.model

data class ExpenseParticipant(
    val id: Long = 0,
    val expenseId: Long,
    val memberId: Long,
    val shareAmount: Double,
    val sharePercentage: Double? = null,
    val shareUnits: Int? = null,
    val isIncluded: Boolean = true
)
