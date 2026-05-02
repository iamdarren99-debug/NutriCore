package com.nutricore.app.data.repository

import com.nutricore.app.data.local.dao.*
import com.nutricore.app.data.local.entity.*
import com.nutricore.app.domain.model.*
import com.nutricore.app.domain.repository.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneOffset
import javax.inject.Inject

class WeightRepositoryImpl @Inject constructor(private val dao: WeightDao) : WeightRepository {
    override fun getWeightEntries(limit: Int) = dao.getEntries(limit).map { list ->
        list.map { WeightEntry(it.id, it.weightKg, LocalDate.ofEpochDay(it.recordedAtEpoch), it.note) }
    }
    override suspend fun insertWeightEntry(entry: WeightEntry) =
        dao.insert(WeightEntryEntity(entry.id, entry.weightKg, entry.recordedAt.toEpochDay(), entry.note))
    override suspend fun deleteWeightEntry(id: Long) = dao.deleteById(id)
}

class WaterRepositoryImpl @Inject constructor(private val dao: WaterDao) : WaterRepository {
    override fun getWaterEntriesForDate(date: LocalDate): Flow<List<WaterEntry>> {
        val (s, e) = date.epochRange()
        return dao.getEntriesForRange(s, e).map { list ->
            list.map { WaterEntry(it.id, it.amountMl, LocalDateTime.ofEpochSecond(it.loggedAtEpoch, 0, ZoneOffset.UTC)) }
        }
    }
    override suspend fun addWater(entry: WaterEntry) =
        dao.insert(WaterEntryEntity(entry.id, entry.amountMl, entry.loggedAt.toEpochSecond(ZoneOffset.UTC)))
    override suspend fun removeWater(id: Long) = dao.deleteById(id)
    override fun getTotalForDate(date: LocalDate): Flow<Int> {
        val (s, e) = date.epochRange()
        return dao.getTotalForRange(s, e)
    }
    private fun LocalDate.epochRange(): Pair<Long, Long> {
        val s = atStartOfDay().toEpochSecond(ZoneOffset.UTC)
        return s to (s + 86399L)
    }
}

class BiometricRepositoryImpl @Inject constructor(private val dao: BiometricDao) : BiometricRepository {
    override fun getEntries(type: BiometricType, limit: Int) = dao.getEntries(type.name, limit).map { list ->
        list.map { BiometricEntry(it.id, BiometricType.valueOf(it.type), it.value, it.unit,
            LocalDateTime.ofEpochSecond(it.recordedAtEpoch, 0, ZoneOffset.UTC), it.note) }
    }
    override suspend fun insertEntry(entry: BiometricEntry) =
        dao.insert(BiometricEntryEntity(entry.id, entry.type.name, entry.value, entry.unit,
            entry.recordedAt.toEpochSecond(ZoneOffset.UTC), entry.note))
    override suspend fun deleteEntry(id: Long) = dao.deleteById(id)
}

class StreakRepositoryImpl @Inject constructor(private val dao: StreakDao) : StreakRepository {
    override fun getStreak(): Flow<Streak> = dao.getStreak().map { entity ->
        if (entity == null) Streak(0, 0, null)
        else Streak(entity.currentDays, entity.longestDays,
            entity.lastLoggedEpoch?.let { LocalDate.ofEpochDay(it) })
    }
    override suspend fun recordLogDay(date: LocalDate) {
        // TODO: calculate new streak from current entity + date
    }
}
