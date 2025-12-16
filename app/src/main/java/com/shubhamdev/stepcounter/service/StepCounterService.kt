package com.shubhamdev.stepcounter.service

import android.content.Context
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.IBinder
import android.widget.Toast
import androidx.lifecycle.LifecycleService
import androidx.lifecycle.lifecycleScope
import com.shubhamdev.stepcounter.data.DebugLogger
import com.shubhamdev.stepcounter.domain.repository.StepRepository
import com.shubhamdev.stepcounter.logging.FirebaseLogger
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class StepCounterService : LifecycleService() {

    @Inject lateinit var repository: StepRepository

    private lateinit var sensorManager: SensorManager
    private var listener: SensorEventListener? = null
    private var todaySteps: Int = 0

    override fun onCreate() {
        super.onCreate()
        StepNotification.createChannel(this)
        startForeground(1, StepNotification.createNotification(this, 0))
        FirebaseLogger.logEvent(this, "service_created")

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        setupSensors()
    }

    private fun setupSensors() {
        lifecycleScope.launch {
            todaySteps = runCatching { repository.getTodayStepsOnce() }.getOrElse { 0 }
            FirebaseLogger.logEvent(this@StepCounterService, "initial_steps", mapOf("steps" to todaySteps))

            val detector = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_DETECTOR)
            if (detector != null) {
                listener = StepSensorListener {
                    onStepDetected()
                }
                sensorManager.registerListener(listener, detector, SensorManager.SENSOR_DELAY_NORMAL)
                FirebaseLogger.logEvent(this@StepCounterService, "detector_registered")
                return@launch
            }

            // Fallback to TYPE_STEP_COUNTER with simple diff
            val counter = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)
            if (counter == null) {
                FirebaseLogger.logEvent(this@StepCounterService, "sensor_missing")
                stopSelf()
                return@launch
            }
            var baseline: Int? = null
            listener = object : SensorEventListener {
                override fun onSensorChanged(event: SensorEvent?) {
                    if (event?.sensor?.type != Sensor.TYPE_STEP_COUNTER) return
                    val total = event.values[0].toInt()
                    if (baseline == null) {
                        baseline = total
                        FirebaseLogger.logEvent(this@StepCounterService, "counter_baseline", mapOf("total" to total))
                        return
                    }
                    val stepsNow = (total - (baseline ?: total)).coerceAtLeast(0)
                    saveSteps(stepsNow)
                }

                override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
            }
            sensorManager.registerListener(listener, counter, SensorManager.SENSOR_DELAY_NORMAL)
            FirebaseLogger.logEvent(this@StepCounterService, "counter_registered")
        }
    }

    private fun onStepDetected() {
        saveSteps(todaySteps + 1)
    }

    private fun saveSteps(newSteps: Int) {
        todaySteps = newSteps
        val notification = StepNotification.createNotification(this, todaySteps)
        startForeground(1, notification)

        lifecycleScope.launch {
            try {
                repository.updateStepsForToday(todaySteps)
                FirebaseLogger.logEvent(this@StepCounterService, "steps_updated", mapOf("steps" to todaySteps))
            } catch (t: Throwable) {
                FirebaseLogger.logEvent(this@StepCounterService, "error_update_steps", mapOf("msg" to (t.localizedMessage ?: "error")))
            }
        }
    }

    override fun onDestroy() {
        listener?.let {
            sensorManager.unregisterListener(it)
        }
        FirebaseLogger.logEvent(this, "service_destroyed")
        super.onDestroy()
    }
}
