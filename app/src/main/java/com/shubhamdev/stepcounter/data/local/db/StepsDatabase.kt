package com.shubhamdev.stepcounter.data.local.db


import androidx.room.Database
import androidx.room.RoomDatabase
import com.shubhamdev.stepcounter.data.local.dao.StepsDao
import com.shubhamdev.stepcounter.data.local.entity.StepEntity

@Database(
    entities = [StepEntity::class],
    version = 1,
    exportSchema = false
)
abstract class StepsDatabase : RoomDatabase() {
    abstract fun stepsDao(): StepsDao
}
