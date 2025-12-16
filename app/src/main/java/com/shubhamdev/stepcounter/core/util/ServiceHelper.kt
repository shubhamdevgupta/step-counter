package com.shubhamdev.stepcounter.core.util

import android.content.Context
import android.content.Intent
import android.os.Build
import android.widget.Toast
import com.shubhamdev.stepcounter.data.DebugLogger
import com.shubhamdev.stepcounter.service.StepCounterService

object ServiceHelper {
    fun startStepService(context: Context) {
        val intent = Intent(context, StepCounterService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(intent)
            DebugLogger.log("SERVICE", "Foreground service STARTED")
        } else {
            context.startService(intent)
            DebugLogger.log("SERVICE", "Service STARTED")
        }
    }

    fun stopStepService(context: Context) {
        val intent = Intent(context, StepCounterService::class.java)
        DebugLogger.log("SERVICE", "Service STOP REQUESTED")
        context.stopService(intent)
    }
}
