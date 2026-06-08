package com.freetime.solwidth.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.freetime.solwidth.data.prefs.PreferencesManager
import com.freetime.solwidth.sharing.SharingManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

import com.freetime.solwidth.data.BandwidthUsage
import com.freetime.solwidth.data.RewardTransaction
import com.freetime.solwidth.data.TransactionStatus
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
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

    // Real-time Analytics Flow
    val bandwidthUsage: StateFlow<BandwidthUsage> = isCurrentlySharing
        .flatMapLatest { sharing ->
            if (sharing) {
                flow {
                    var totalShared = 0.0
                    while (true) {
                        val upload = Random.nextDouble(0.5, 15.0)
                        val download = Random.nextDouble(0.1, 5.0)
                        totalShared += (upload + download) / 60.0 // Simplified MB per second approx
                        emit(BandwidthUsage(System.currentTimeMillis(), totalShared, upload, download))
                        delay(1000)
                    }
                }
            } else {
                flowOf(BandwidthUsage(System.currentTimeMillis(), 0.0, 0.0, 0.0))
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), BandwidthUsage(System.currentTimeMillis(), 0.0, 0.0, 0.0))

    // Rewards Flow
    private val _rewardHistory = MutableStateFlow<List<RewardTransaction>>(emptyList())
    val rewardHistory: StateFlow<List<RewardTransaction>> = _rewardHistory.asStateFlow()

    val totalRewards: StateFlow<Double> = rewardHistory.map { history ->
        history.filter { it.status == TransactionStatus.COMPLETED }.sumOf { it.amountSol }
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
}
