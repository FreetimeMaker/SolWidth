package com.freetime.solwidth.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.freetime.solwidth.data.prefs.PreferencesManager
import com.freetime.solwidth.sharing.SharingManager
import com.freetime.solwidth.data.RewardTransaction
import com.freetime.solwidth.data.TransactionStatus
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlin.random.Random

class MainViewModel(
    private val preferencesManager: PreferencesManager,
    private val sharingManager: SharingManager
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

    // Rewards Flow
    private val _rewardHistory = MutableStateFlow<List<RewardTransaction>>(emptyList())
    val rewardHistory: StateFlow<List<RewardTransaction>> = _rewardHistory.asStateFlow()

    val totalRewards: StateFlow<Double> = rewardHistory.map { history ->
        history.sumOf { it.amountSolWidth }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    init {
        // Mock some initial history
        _rewardHistory.value = listOf(
            RewardTransaction("1", 0.005, System.currentTimeMillis() - 86400000, TransactionStatus.COMPLETED),
            RewardTransaction("2", 0.003, System.currentTimeMillis() - 172800000, TransactionStatus.COMPLETED),
            RewardTransaction("3", 0.008, System.currentTimeMillis() - 259200000, TransactionStatus.COMPLETED)
        )

        // Simulate periodic rewards when sharing
        viewModelScope.launch {
            isCurrentlySharing.collectLatest { sharing ->
                if (sharing) {
                    while (true) {
                        delay(30000) // Reward every 30 seconds for demo
                        val newReward = RewardTransaction(
                            Random.nextInt(1000, 9999).toString(),
                            Random.nextDouble(0.0001, 0.001),
                            System.currentTimeMillis(),
                            TransactionStatus.COMPLETED
                        )
                        _rewardHistory.value = listOf(newReward) + _rewardHistory.value
                    }
                }
            }
        }
    }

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
                // Simulate sending to the wallet address
                val withdrawalTransaction = RewardTransaction(
                    id = "WDR-" + Random.nextInt(10000, 99999).toString(),
                    amountSolWidth = -currentRewards,
                    timestamp = System.currentTimeMillis(),
                    status = TransactionStatus.COMPLETED
                )
                _rewardHistory.value = listOf(withdrawalTransaction) + _rewardHistory.value
            }
        }
    }
}
