package com.freetime.solwidth.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed class SolWidthNavKey : NavKey {
    @Serializable
    data object Donation : SolWidthNavKey()
    @Serializable
    data object Dashboard : SolWidthNavKey()
    @Serializable
    data object Analytics : SolWidthNavKey()
    @Serializable
    data object Rewards : SolWidthNavKey()
    @Serializable
    data object Settings : SolWidthNavKey()
}
