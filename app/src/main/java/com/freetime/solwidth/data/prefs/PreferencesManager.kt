package com.freetime.solwidth.data.prefs

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "solwidth_prefs")

class PreferencesManager(private val context: Context) {

    private object PreferencesKeys {
        val IS_SHARING_ENABLED = booleanPreferencesKey("is_sharing_enabled")
        val WIFI_ONLY = booleanPreferencesKey("wifi_only")
        val BATTERY_PRIORITY = booleanPreferencesKey("battery_priority")
        val WALLET_ADDRESS = stringPreferencesKey("wallet_address")
    }

    val isSharingEnabled: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[PreferencesKeys.IS_SHARING_ENABLED] ?: false
    }

    val isWifiOnly: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[PreferencesKeys.WIFI_ONLY] ?: true
    }

    val isBatteryPriority: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[PreferencesKeys.BATTERY_PRIORITY] ?: false
    }

    val walletAddress: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[PreferencesKeys.WALLET_ADDRESS] ?: ""
    }

    suspend fun setSharingEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.IS_SHARING_ENABLED] = enabled
        }
    }

    suspend fun setWifiOnly(wifiOnly: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.WIFI_ONLY] = wifiOnly
        }
    }

    suspend fun setBatteryPriority(batteryPriority: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.BATTERY_PRIORITY] = batteryPriority
        }
    }

    suspend fun setWalletAddress(address: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.WALLET_ADDRESS] = address
        }
    }
}
