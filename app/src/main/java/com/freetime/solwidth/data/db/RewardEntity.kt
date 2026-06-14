package com.freetime.solwidth.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.freetime.solwidth.data.RewardTransaction
import com.freetime.solwidth.data.TransactionStatus

@Entity(tableName = "rewards")
data class RewardEntity(
    @PrimaryKey val id: String,
    val amountSolWidth: Double,
    val timestamp: Long,
    val status: String
)

fun RewardEntity.toDomain() = RewardTransaction(
    id = id,
    amountSolWidth = amountSolWidth,
    timestamp = timestamp,
    status = TransactionStatus.valueOf(status)
)

fun RewardTransaction.toEntity() = RewardEntity(
    id = id,
    amountSolWidth = amountSolWidth,
    timestamp = timestamp,
    status = status.name
)
