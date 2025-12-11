package com.shubhamdev.stepcounter.service


import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener

class StepSensorListener(
    private val onStepsChanged: (Int) -> Unit
) : SensorEventListener {

    private var initialSteps: Int? = null

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_STEP_COUNTER) {
            val totalSteps = event.values[0].toInt()

            if (initialSteps == null) {
                initialSteps = totalSteps
            }

            val todaySteps = totalSteps - (initialSteps ?: totalSteps)
            onStepsChanged(todaySteps)
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}
