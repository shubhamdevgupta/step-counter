package com.shubhamdev.stepcounter.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import com.shubhamdev.stepcounter.R

object StepNotification {

    const val CHANNEL_ID = "step_counter_channel"

    fun createChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Step Counter Service",
                NotificationManager.IMPORTANCE_LOW
            )

            val manager = context.getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }

    fun createNotification(context: Context, steps: Int): Notification {
        return NotificationCompat.Builder(context, CHANNEL_ID)
            .setContentTitle("Step Counter Running")
            .setContentText("Steps today: $steps")
            .setSmallIcon(R.drawable.ic_walk)
            .setOngoing(true)
            .build()
    }
}
