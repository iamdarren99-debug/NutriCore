package com.nutricore.app.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.room.Room
import com.nutricore.app.data.local.AppDatabase
import com.nutricore.app.data.repository.*
import com.nutricore.app.domain.repository.*
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "nutricore_prefs")

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "nutricore.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideFoodEntryDao(db: AppDatabase) = db.foodEntryDao()
    @Provides fun provideWeightDao(db: AppDatabase)     = db.weightDao()
    @Provides fun provideWaterDao(db: AppDatabase)      = db.waterDao()
    @Provides fun provideBiometricDao(db: AppDatabase)  = db.biometricDao()
    @Provides fun provideStreakDao(db: AppDatabase)      = db.streakDao()
    @Provides fun provideCorrectedMealDao(db: AppDatabase) = db.correctedMealDao()

    @Provides
    @Singleton
    fun provideDataStore(@ApplicationContext context: Context): DataStore<Preferences> =
        context.dataStore
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds @Singleton abstract fun bindFoodRepository(impl: FoodRepositoryImpl): FoodRepository
    @Binds @Singleton abstract fun bindWeightRepository(impl: WeightRepositoryImpl): WeightRepository
    @Binds @Singleton abstract fun bindWaterRepository(impl: WaterRepositoryImpl): WaterRepository
    @Binds @Singleton abstract fun bindBiometricRepository(impl: BiometricRepositoryImpl): BiometricRepository
    @Binds @Singleton abstract fun bindStreakRepository(impl: StreakRepositoryImpl): StreakRepository
    @Binds @Singleton abstract fun bindAIScanRepository(impl: AIScanRepositoryImpl): AIScanRepository
    @Binds @Singleton abstract fun bindUserRepository(impl: UserRepositoryImpl): UserRepository
}
