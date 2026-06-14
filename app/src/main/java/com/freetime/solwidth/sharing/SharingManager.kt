package com.freetime.solwidth.sharing

import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import com.freetime.solwidth.data.db.RewardDao
import com.freetime.solwidth.data.prefs.PreferencesManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SharingManager(
    private val context: Context,
    private val preferencesManager: PreferencesManager,
    private val rewardDao: RewardDao
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    
    private val _isCurrentlySharing = MutableStateFlow(false)
    val isCurrentlySharing: StateFlow<Boolean> = _isCurrentlySharing.asStateFlow()

    init {
        scope.launch {
            preferencesManager.isSharingEnabled.collectLatest { enabled ->
                if (enabled) {
                    startSharing()
                } else {
                    stopSharing()
                }
            }
        }
    }

    private fun startSharing() {
        Log.d("SharingManager", "Starting bandwidth sharing service...")
        val intent = Intent(context, BandwidthSharingService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(intent)
        } else {
            context.startService(intent)
        }
        _isCurrentlySharing.value = true
    }

    private fun stopSharing() {
        Log.d("SharingManager", "Stopping bandwidth sharing service...")
        val intent = Intent(context, BandwidthSharingService::class.java)
        context.stopService(intent)
        _isCurrentlySharing.value = false
    }

    suspend fun toggleSharing(enabled: Boolean) {
        preferencesManager.setSharingEnabled(enabled)
    }
}
