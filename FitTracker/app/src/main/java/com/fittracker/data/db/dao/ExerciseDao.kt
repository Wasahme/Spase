package com.fittracker.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.fittracker.data.db.entities.Exercise
import kotlinx.coroutines.flow.Flow

@Dao
interface ExerciseDao {
	@Query("SELECT * FROM exercises ORDER BY name ASC")
	fun getAll(): Flow<List<Exercise>>

	@Insert(onConflict = OnConflictStrategy.REPLACE)
	suspend fun upsertAll(exercises: List<Exercise>)
}