package com.nutricore.app.data.repository

import com.nutricore.app.data.local.dao.FoodEntryDao
import com.nutricore.app.data.local.entity.FoodEntryEntity
import com.nutricore.app.domain.model.*
import com.nutricore.app.domain.repository.FoodRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneOffset
import javax.inject.Inject

class FoodRepositoryImpl @Inject constructor(
    private val dao: FoodEntryDao,
) : FoodRepository {

    override fun getEntriesForDate(date: LocalDate): Flow<List<FoodEntry>> {
        val start = date.atStartOfDay().toEpochSecond(ZoneOffset.UTC)
        val end   = date.plusDays(1).atStartOfDay().toEpochSecond(ZoneOffset.UTC) - 1
        return dao.getEntriesForDateRange(start, end).map { list -> list.map { it.toDomain() } }
    }

    override fun getEntriesForDateRange(start: LocalDate, end: LocalDate): Flow<List<FoodEntry>> {
        val startEpoch = start.atStartOfDay().toEpochSecond(ZoneOffset.UTC)
        val endEpoch   = end.plusDays(1).atStartOfDay().toEpochSecond(ZoneOffset.UTC) - 1
        return dao.getEntriesForDateRange(startEpoch, endEpoch).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertEntry(entry: FoodEntry) = dao.insert(entry.toEntity())
    override suspend fun updateEntry(entry: FoodEntry) = dao.update(entry.toEntity())
    override suspend fun deleteEntry(id: Long) = dao.deleteById(id)
    override suspend fun searchFoods(query: String) = dao.searchByName(query).map { it.toDomain() }

    private fun FoodEntryEntity.toDomain() = FoodEntry(
        id          = id,
        foodName    = foodName,
        brandName   = brandName,
        mealType    = MealType.valueOf(mealType),
        portionSize = portionSize,
        portionUnit = portionUnit,
        nutrition   = NutritionFacts(
            macros = MacroNutrients(calories, proteinG, carbsG, fatG, fiberG, sugarG),
            micros = MicroNutrients(
                vitaminA_mcg = vitaminA_mcg, vitaminC_mg = vitaminC_mg,
                vitaminD_mcg = vitaminD_mcg, calcium_mg = calcium_mg,
                iron_mg = iron_mg, sodium_mg = sodium_mg, potassium_mg = potassium_mg,
            ),
        ),
        loggedAt    = LocalDateTime.ofEpochSecond(loggedAtEpoch, 0, ZoneOffset.UTC),
        source      = EntrySource.valueOf(source),
        aiScanId    = aiScanId,
    )

    private fun FoodEntry.toEntity() = FoodEntryEntity(
        id          = id,
        foodName    = foodName,
        brandName   = brandName,
        mealType    = mealType.name,
        portionSize = portionSize,
        portionUnit = portionUnit,
        calories    = nutrition.macros.calories,
        proteinG    = nutrition.macros.proteinG,
        carbsG      = nutrition.macros.carbsG,
        fatG        = nutrition.macros.fatG,
        fiberG      = nutrition.macros.fiberG,
        sugarG      = nutrition.macros.sugarG,
        vitaminA_mcg = nutrition.micros.vitaminA_mcg,
        vitaminC_mg  = nutrition.micros.vitaminC_mg,
        vitaminD_mcg = nutrition.micros.vitaminD_mcg,
        calcium_mg   = nutrition.micros.calcium_mg,
        iron_mg      = nutrition.micros.iron_mg,
        sodium_mg    = nutrition.micros.sodium_mg,
        potassium_mg = nutrition.micros.potassium_mg,
        loggedAtEpoch = loggedAt.toEpochSecond(ZoneOffset.UTC),
        source       = source.name,
        aiScanId     = aiScanId,
    )
}
