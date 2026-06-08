package com.freetime.solwidth.sharing

import android.content.Context
import android.util.Log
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
    private val preferencesManager: PreferencesManager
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
        // Logic to start background bandwidth sharing
        Log.d("SharingManager", "Starting bandwidth sharing...")
        _isCurrentlySharing.value = true
        // In a real app, this would start a Foreground Service
    }

    private fun stopSharing() {
        // Logic to stop background bandwidth sharing
        Log.d("SharingManager", "Stopping bandwidth sharing...")
        _isCurrentlySharing.value = false
    }

    suspend fun toggleSharing(enabled: Boolean) {
        preferencesManager.setSharingEnabled(enabled)
    }
}
