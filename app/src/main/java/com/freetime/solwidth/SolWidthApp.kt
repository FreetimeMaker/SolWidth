package com.freetime.solwidth

import android.app.Application
import com.freetime.solwidth.data.prefs.PreferencesManager
import com.freetime.solwidth.sharing.SharingManager

class SolWidthApp : Application() {
    
    lateinit var preferencesManager: PreferencesManager
        private set
        
    lateinit var sharingManager: SharingManager
        private set

    override fun onCreate() {
        super.onCreate()
        preferencesManager = PreferencesManager(this)
        sharingManager = SharingManager(this, preferencesManager)
    }
}
