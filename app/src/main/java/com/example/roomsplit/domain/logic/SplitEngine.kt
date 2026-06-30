package com.example.roomsplit.domain.logic

import com.example.roomsplit.domain.model.Expense
import com.example.roomsplit.domain.model.ExpenseParticipant
import com.example.roomsplit.domain.model.SplitType

object SplitEngine {
    fun calculateShares(
        amount: Double,
        participants: List<ExpenseParticipant>,
        splitType: SplitType
    ): List<ExpenseParticipant> {
        return when (splitType) {
            SplitType.EQUAL -> calculateEqualSplit(amount, participants)
            SplitType.PERCENTAGE -> calculatePercentageSplit(amount, participants)
            SplitType.SHARES -> calculateSharesSplit(amount, participants)
            SplitType.EXACT -> calculateExactSplit(amount, participants)
            SplitType.UNEQUAL -> participants // Already set by user
            SplitType.EXCLUDE -> calculateExcludeSplit(amount, participants)
        }
    }

    private fun calculateEqualSplit(amount: Double, participants: List<ExpenseParticipant>): List<ExpenseParticipant> {
        val includedCount = participants.count { it.isIncluded }
        if (includedCount == 0) return participants
        val share = amount / includedCount
        return participants.map { 
            if (it.isIncluded) it.copy(shareAmount = share) else it.copy(shareAmount = 0.0)
        }
    }

    private fun calculatePercentageSplit(amount: Double, participants: List<ExpenseParticipant>): List<ExpenseParticipant> {
        return participants.map { 
            val share = (amount * (it.sharePercentage ?: 0.0)) / 100.0
            it.copy(shareAmount = share)
        }
    }

    private fun calculateSharesSplit(amount: Double, participants: List<ExpenseParticipant>): List<ExpenseParticipant> {
        val totalUnits = participants.sumOf { it.shareUnits ?: 0 }
        if (totalUnits == 0) return participants
        val shareValue = amount / totalUnits
        return participants.map { 
            it.copy(shareAmount = shareValue * (it.shareUnits ?: 0))
        }
    }

    private fun calculateExactSplit(amount: Double, participants: List<ExpenseParticipant>): List<ExpenseParticipant> {
        return participants // shareAmount is already set by user
    }

    private fun calculateExcludeSplit(amount: Double, participants: List<ExpenseParticipant>): List<ExpenseParticipant> {
        return calculateEqualSplit(amount, participants) // Same as EQUAL but uses isIncluded
    }
}
