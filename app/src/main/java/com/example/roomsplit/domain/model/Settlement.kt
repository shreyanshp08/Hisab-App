package com.example.roomsplit.domain.model

data class Settlement(
    val id: Long = 0,
    val groupId: Long,
    val fromUser: Long,
    val toUser: Long,
    val amount: Double,
    val createdAt: Long = System.currentTimeMillis()
)
