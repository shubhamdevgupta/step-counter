package com.shubhamdev.stepcounter.logging

import android.content.Context
import android.provider.Settings
import com.google.firebase.database.FirebaseDatabase
import com.shubhamdev.stepcounter.data.DebugLogger

object FirebaseLogger {
    private val db = FirebaseDatabase.getInstance()

    fun logEvent(context: Context, event: String, payload: Map<String, Any>? = null) {
        try {
            val deviceId = Settings.Secure.getString(
                context.contentResolver,
                Settings.Secure.ANDROID_ID
            ) ?: "unknown"
            val ts = System.currentTimeMillis()
            val data = mutableMapOf<String, Any>(
                "event" to event,
                "ts" to ts,
                "device" to deviceId
            )
            payload?.let { data.putAll(it) }

            db.getReference("debug")
                .child(deviceId)
                .child(ts.toString())
                .setValue(data)
                .addOnFailureListener {
                    DebugLogger.log("FIREBASE", "Write failed: ${it.localizedMessage}")
                }
        } catch (t: Throwable) {
            DebugLogger.log("FIREBASE", "Exception: ${t.localizedMessage}")
        }
    }
}

