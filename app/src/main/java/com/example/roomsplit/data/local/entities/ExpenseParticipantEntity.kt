package com.example.roomsplit.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.roomsplit.domain.model.ExpenseParticipant

@Entity(tableName = "expense_participants")
data class ExpenseParticipantEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val expenseId: Long,
    val memberId: Long,
    val shareAmount: Double,
    val sharePercentage: Double?,
    val shareUnits: Int?,
    val isIncluded: Boolean
)

fun ExpenseParticipantEntity.toDomain() = ExpenseParticipant(
    id = id,
    expenseId = expenseId,
    memberId = memberId,
    shareAmount = shareAmount,
    sharePercentage = sharePercentage,
    shareUnits = shareUnits,
    isIncluded = isIncluded
)

fun ExpenseParticipant.toEntity() = ExpenseParticipantEntity(
    id = id,
    expenseId = expenseId,
    memberId = memberId,
    shareAmount = shareAmount,
    sharePercentage = sharePercentage,
    shareUnits = shareUnits,
    isIncluded = isIncluded
)
