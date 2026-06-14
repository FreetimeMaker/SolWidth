package com.freetime.solwidth.sharing

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.freetime.solwidth.R
import com.freetime.solwidth.SolWidthApp
import com.freetime.solwidth.data.db.RewardEntity
import com.freetime.solwidth.data.TransactionStatus
import kotlinx.coroutines.*
import kotlin.random.Random

class BandwidthSharingService : Service() {

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var sharingJob: Job? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        createNotificationChannel()
        startForeground(NOTIFICATION_ID, createNotification())
        
        startSharingLogic()
        
        return START_STICKY
    }

    private fun startSharingLogic() {
        sharingJob?.cancel()
        sharingJob = serviceScope.launch {
            val app = application as SolWidthApp
            val rewardDao = app.database.rewardDao()
            
            while (isActive) {
                // Simulate earning every 1 minute
                delay(60000)
                
                val amount = Random.nextDouble(0.0001, 0.0005)
                val reward = RewardEntity(
                    id = "RWD-" + Random.nextInt(100000, 999999).toString(),
                    amountSolWidth = amount,
                    timestamp = System.currentTimeMillis(),
                    status = TransactionStatus.COMPLETED.name
                )
                
                rewardDao.insertReward(reward)
            }
        }
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val serviceChannel = NotificationChannel(
                CHANNEL_ID,
                "SolWidth Bandwidth Sharing",
                NotificationManager.IMPORTANCE_LOW
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(serviceChannel)
        }
    }

    private fun createNotification(): Notification {
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("SolWidth Active")
            .setContentText("Your bandwidth is being monetized...")
            .setSmallIcon(R.drawable.ic_launcher_foreground) // Use existing icon
            .build()
    }

    override fun onDestroy() {
        super.onDestroy()
        sharingJob?.cancel()
        serviceScope.cancel()
    }

    companion object {
        private const val CHANNEL_ID = "bandwidth_sharing_channel"
        private const val NOTIFICATION_ID = 1
    }
}
