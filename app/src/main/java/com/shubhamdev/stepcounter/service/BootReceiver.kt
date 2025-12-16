package com.shubhamdev.stepcounter.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import com.shubhamdev.stepcounter.data.DebugLogger
import com.shubhamdev.stepcounter.logging.FirebaseLogger

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            DebugLogger.log("BOOT", "BOOT_COMPLETED received, starting StepCounterService")
            FirebaseLogger.logEvent(context, "boot_completed")
            val service = Intent(context, StepCounterService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(service)
            } else {
                context.startService(service)
            }
        }
    }
}
