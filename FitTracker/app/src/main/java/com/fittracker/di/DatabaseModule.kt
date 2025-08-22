package com.fittracker.di

import android.content.Context
import androidx.room.Room
import com.fittracker.data.db.FitDatabase
import com.fittracker.data.db.dao.ExerciseDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
	@Provides
	@Singleton
	fun provideDatabase(@ApplicationContext context: Context): FitDatabase =
		Room.databaseBuilder(context, FitDatabase::class.java, "fittracker.db").build()

	@Provides
	fun provideExerciseDao(db: FitDatabase): ExerciseDao = db.exerciseDao()
}