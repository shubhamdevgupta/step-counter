package com.shubhamdev.stepcounter.service

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import com.shubhamdev.stepcounter.data.DebugLogger

class StepSensorListener(
    private val onStepDetected: () -> Unit
) : SensorEventListener {

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_STEP_DETECTOR) {
            DebugLogger.log("SENSOR", "STEP_DETECTED")
            onStepDetected()
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // no-op
    }
}
