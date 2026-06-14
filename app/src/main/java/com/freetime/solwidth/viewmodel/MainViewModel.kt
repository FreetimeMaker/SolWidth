package com.freetime.solwidth.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.freetime.solwidth.data.db.RewardDao
import com.freetime.solwidth.data.db.RewardEntity
import com.freetime.solwidth.data.db.toDomain
import com.freetime.solwidth.data.prefs.PreferencesManager
import com.freetime.solwidth.sharing.SharingManager
import com.freetime.solwidth.data.RewardTransaction
import com.freetime.solwidth.data.TransactionStatus
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlin.random.Random

class MainViewModel(
    private val preferencesManager: PreferencesManager,
    private val sharingManager: SharingManager,
    private val rewardDao: RewardDao
) : ViewModel() {

    val isSharingEnabled: StateFlow<Boolean> = preferencesManager.isSharingEnabled
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val isWifiOnly: StateFlow<Boolean> = preferencesManager.isWifiOnly
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    val isBatteryPriority: StateFlow<Boolean> = preferencesManager.isBatteryPriority
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val isCurrentlySharing: StateFlow<Boolean> = sharingManager.isCurrentlySharing

    val walletAddress: StateFlow<String> = preferencesManager.walletAddress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "")

    // Rewards Flow from Database
    val rewardHistory: StateFlow<List<RewardTransaction>> = rewardDao.getAllRewards()
        .map { entities -> entities.map { it.toDomain() } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalRewards: StateFlow<Double> = rewardDao.getTotalRewards()
        .map { it ?: 0.0 }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    fun toggleSharing(enabled: Boolean) {
        viewModelScope.launch {
            sharingManager.toggleSharing(enabled)
        }
    }

    fun setWifiOnly(enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setWifiOnly(enabled)
        }
    }

    fun setBatteryPriority(enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setBatteryPriority(enabled)
        }
    }

    fun setWalletAddress(address: String) {
        viewModelScope.launch {
            preferencesManager.setWalletAddress(address)
        }
    }

    fun withdrawRewards() {
        val currentRewards = totalRewards.value
        val address = walletAddress.value
        
        if (currentRewards > 0 && address.isNotEmpty()) {
            viewModelScope.launch {
                val withdrawalTransaction = RewardEntity(
                    id = "WDR-" + Random.nextInt(10000, 99999).toString(),
                    amountSolWidth = -currentRewards,
                    timestamp = System.currentTimeMillis(),
                    status = TransactionStatus.COMPLETED.name
                )
                rewardDao.insertReward(withdrawalTransaction)
            }
        }
    }
}
