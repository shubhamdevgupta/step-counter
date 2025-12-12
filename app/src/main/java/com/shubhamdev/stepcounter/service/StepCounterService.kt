package com.shubhamdev.stepcounter.service

import android.content.Context
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorManager
import android.os.IBinder
import androidx.lifecycle.LifecycleService
import androidx.lifecycle.lifecycleScope
import com.shubhamdev.stepcounter.data.DebugLogger
import com.shubhamdev.stepcounter.domain.repository.StepRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class StepCounterService : LifecycleService() {

    @Inject lateinit var repository: StepRepository

    private lateinit var sensorManager: SensorManager
    private var listener: StepSensorListener? = null

    override fun onCreate() {
        super.onCreate()

        StepNotification.createChannel(this)
        startForeground(1, StepNotification.createNotification(this, 0))

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)

        if (stepSensor != null) {

            // We'll fetch baseline from repo in lifecycleScope (suspend) then create listener
            lifecycleScope.launch {
                val baseline = try {
                    repository.getStepBaseline() // suspend
                } catch (t: Throwable) {
                    t.printStackTrace(); null
                }

                listener = StepSensorListener(
                    initialBaseline = baseline,
                    onNewBaselineNeeded = { totalAtEvent ->
                        // Save baseline to repo (suspend) — do it here in coroutine
                        lifecycleScope.launch {
                            try {
                                repository.saveStepBaseline(totalAtEvent)
                            } catch (t: Throwable) { t.printStackTrace() }
                        }
                    },
                    onStepsChanged = { todaySteps ->
                        // update DB and notification
                        updateSteps(todaySteps)
                    }
                )

                // register listener ONCE we have created it
                sensorManager.registerListener(listener, stepSensor, SensorManager.SENSOR_DELAY_NORMAL)
            }
        }
    }

    private fun updateSteps(steps: Int) {
        DebugLogger.log("SERVICE", "Updating steps: $steps")
        DebugLogger.toast(this, "Steps updated: $steps") // remove once confirmed
        DebugLogger.log("SERVICE", "updateSteps() called with $steps")

        val notification = StepNotification.createNotification(this, steps)
        startForeground(1, notification)

        lifecycleScope.launch {
            repository.updateStepsForToday(steps)
            DebugLogger.log("DB", "Saved $steps steps to database")
        }
    }


    override fun onDestroy() {
        listener?.let { sensorManager.unregisterListener(it) }
        super.onDestroy()
    }
}
