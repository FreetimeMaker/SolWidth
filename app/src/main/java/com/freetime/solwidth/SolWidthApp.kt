package com.freetime.solwidth

import android.app.Application
import com.freetime.solwidth.data.prefs.PreferencesManager
import com.freetime.solwidth.sharing.SharingManager

import com.freetime.solwidth.data.db.AppDatabase

class SolWidthApp : Application() {
    
    lateinit var preferencesManager: PreferencesManager
        private set
        
    lateinit var sharingManager: SharingManager
        private set

    val database by lazy { AppDatabase.getDatabase(this) }

    override fun onCreate() {
        super.onCreate()
        preferencesManager = PreferencesManager(this)
        sharingManager = SharingManager(this, preferencesManager, database.rewardDao())
    }
}
