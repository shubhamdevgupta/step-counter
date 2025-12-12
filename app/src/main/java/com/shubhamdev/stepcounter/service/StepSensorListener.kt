package com.shubhamdev.stepcounter.service


import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import com.shubhamdev.stepcounter.data.DebugLogger

class StepSensorListener(
    initialBaseline: Int? = null,
    private val onNewBaselineNeeded: (totalCountAtEvent: Int) -> Unit,
    private val onStepsChanged: (todaySteps: Int) -> Unit
) : SensorEventListener {

    // mutable baseline that service can set or listener can request save via callback
    private var baseline: Int? = initialBaseline

    // If service wants to update baseline externally:
    fun setBaseline(b: Int) { baseline = b }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type != Sensor.TYPE_STEP_COUNTER) return

        val total = event.values[0].toInt()
        DebugLogger.log("SENSOR", "Step sensor event: total=$total baseline=$baseline")
        DebugLogger.log("SENSOR", "Raw total = $total baseline=$baseline")

        if (baseline == null) {
            DebugLogger.log("SENSOR", "Saving new baseline=$total")

            onNewBaselineNeeded(total)
            baseline = total
            return
        }

        val todaySteps = (total - baseline!!).coerceAtLeast(0)
        DebugLogger.log("SENSOR", "Today=$todaySteps")

        onStepsChanged(todaySteps)
    }


    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}

