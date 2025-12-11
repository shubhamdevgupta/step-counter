package com.shubhamdev.stepcounter.core.util


import android.content.Context
import android.content.Intent
import android.os.Build
import com.shubhamdev.stepcounter.service.StepCounterService

object ServiceHelper {
    fun startStepService(context: Context) {
        val intent = Intent(context, StepCounterService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(intent)
        } else {
            context.startService(intent)
        }
    }

    fun stopStepService(context: Context) {
        val intent = Intent(context, StepCounterService::class.java)
        context.stopService(intent)
    }
}
