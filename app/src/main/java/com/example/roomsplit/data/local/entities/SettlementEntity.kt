package com.example.roomsplit.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.roomsplit.domain.model.Settlement

@Entity(tableName = "settlements")
data class SettlementEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val groupId: Long,
    val fromUser: Long,
    val toUser: Long,
    val amount: Double,
    val createdAt: Long
)

fun SettlementEntity.toDomain() = Settlement(
    id = id,
    groupId = groupId,
    fromUser = fromUser,
    toUser = toUser,
    amount = amount,
    createdAt = createdAt
)

fun Settlement.toEntity() = SettlementEntity(
    id = id,
    groupId = groupId,
    fromUser = fromUser,
    toUser = toUser,
    amount = amount,
    createdAt = createdAt
)
