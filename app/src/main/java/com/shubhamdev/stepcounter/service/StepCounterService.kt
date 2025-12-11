package com.shubhamdev.stepcounter.service

import android.content.Context
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorManager
import android.os.IBinder
import androidx.lifecycle.LifecycleService
import androidx.lifecycle.lifecycleScope
import com.shubhamdev.stepcounter.domain.repository.StepRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class StepCounterService : LifecycleService() {

    @Inject
    lateinit var repository: StepRepository

    private lateinit var sensorManager: SensorManager
    private var listener: StepSensorListener? = null

    override fun onCreate() {
        super.onCreate()

        StepNotification.createChannel(this)
        startForeground(1, StepNotification.createNotification(this, 0))

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)

        if (stepSensor != null) {
            listener = StepSensorListener { steps ->
                updateSteps(steps)
            }
            sensorManager.registerListener(listener, stepSensor, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    private fun updateSteps(steps: Int) {
        // Update notification
        val notification = StepNotification.createNotification(this, steps)
        startForeground(1, notification)

        // Save to DB — repository function is suspend, so use lifecycleScope
        lifecycleScope.launch {
            try {
                repository.updateStepsForToday(steps)
            } catch (t: Throwable) {
                // log or handle failure, but keep service alive
                t.printStackTrace()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        listener?.let { sensorManager.unregisterListener(it) }
    }

    // No need to override onBind unless you have custom binding
    override fun onBind(intent: Intent): IBinder? {
        return super.onBind(intent)
    }
}
