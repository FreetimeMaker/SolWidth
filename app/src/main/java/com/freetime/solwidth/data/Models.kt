package com.freetime.solwidth.data

import kotlinx.serialization.Serializable

@Serializable
data class BandwidthUsage(
    val timestamp: Long,
    val dataUsedMb: Double,
    val uploadSpeedMbps: Double,
    val downloadSpeedMbps: Double
)

@Serializable
data class RewardTransaction(
    val id: String,
    val amountSolWidth: Double,
    val timestamp: Long,
    val status: TransactionStatus
)

enum class TransactionStatus {
    PENDING, COMPLETED, FAILED
}
