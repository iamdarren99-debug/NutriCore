package com.nutricore.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.nutricore.app.data.local.dao.*
import com.nutricore.app.data.local.entity.*

@Database(
    entities = [
        FoodEntryEntity::class,
        WeightEntryEntity::class,
        WaterEntryEntity::class,
        BiometricEntryEntity::class,
        CorrectedMealEntity::class,
        StreakEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun foodEntryDao(): FoodEntryDao
    abstract fun weightDao(): WeightDao
    abstract fun waterDao(): WaterDao
    abstract fun biometricDao(): BiometricDao
    abstract fun streakDao(): StreakDao
    abstract fun correctedMealDao(): CorrectedMealDao
}
