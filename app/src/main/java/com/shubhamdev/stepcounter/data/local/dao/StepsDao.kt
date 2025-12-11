package com.shubhamdev.stepcounter.data.local.dao


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.shubhamdev.stepcounter.data.local.entity.StepEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StepsDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSteps(stepEntity: StepEntity)

    @Query("SELECT * FROM daily_steps WHERE date     = :date LIMIT 1")
    suspend fun getStepsByDate(date: String): StepEntity?

    @Query("SELECT * FROM daily_steps ORDER BY date DESC")
    fun getAllSteps(): Flow<List<StepEntity>>
    @Query("SELECT * FROM daily_steps WHERE date BETWEEN :start AND :end ORDER BY date ASC")
    suspend fun getStepsBetween(start: String, end: String): List<StepEntity>

    // Optional convenience for month (not required if you use getStepsBetween)
   //  @Query("SELECT * FROM daily_steps WHERE date LIKE :monthPrefix || '%' ORDER BY date ASC")
    // suspend fun getStepsForMonthPrefix(monthPrefix: String): List<StepEntity>
    @Query("DELETE FROM daily_steps")
    suspend fun clearAll()
}
