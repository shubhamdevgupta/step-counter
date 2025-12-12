package com.shubhamdev.stepcounter.data


import android.util.Log
import android.widget.Toast
import android.content.Context
import com.google.firebase.database.FirebaseDatabase

data class DebugLog(
    val timestamp: Long = System.currentTimeMillis(),
    val tag: String = "",
    val msg: String = ""
)

object DebugLogger {

    private val dbRef = FirebaseDatabase.getInstance().getReference("debug_logs")

    fun log(tag: String, msg: String) {
        Log.d(tag, msg)

        // Save into Firebase
        val logEntry = DebugLog(
            timestamp = System.currentTimeMillis(),
            tag = tag,
            msg = msg
        )

        dbRef.push().setValue(logEntry)
    }

    fun toast(context: Context, msg: String) {
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
        log("TOAST", msg)
    }
}
