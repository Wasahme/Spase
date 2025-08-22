package com.fittracker.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.fittracker.data.db.dao.ExerciseDao
import com.fittracker.data.db.entities.Exercise

@Database(
	entities = [Exercise::class],
	version = 1,
	exportSchema = true
)
abstract class FitDatabase : RoomDatabase() {
	abstract fun exerciseDao(): ExerciseDao
}