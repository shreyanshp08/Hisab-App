package com.example.roomsplit.domain.model

data class MemberBalance(
    val memberId: Long,
    val totalPaid: Double,
    val totalShare: Double,
    val netBalance: Double
)
