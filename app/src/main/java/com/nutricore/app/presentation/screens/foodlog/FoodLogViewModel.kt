package com.nutricore.app.presentation.screens.foodlog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nutricore.app.domain.model.*
import com.nutricore.app.domain.repository.FoodRepository
import com.nutricore.app.domain.usecase.GetDailyProgressUseCase
import com.nutricore.app.domain.usecase.LogFoodUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

data class FoodLogUiState(
    val selectedDate: LocalDate      = LocalDate.now(),
    val dailyProgress: DailyProgress? = null,
    val searchResults: List<FoodEntry> = emptyList(),
    val searchQuery: String          = "",
    val isSearching: Boolean         = false,
)

@HiltViewModel
class FoodLogViewModel @Inject constructor(
    private val getDailyProgress: GetDailyProgressUseCase,
    private val logFoodUseCase: LogFoodUseCase,
    private val foodRepository: FoodRepository,
) : ViewModel() {

    private val _date = MutableStateFlow(LocalDate.now())
    private val _searchQuery = MutableStateFlow("")
    private val _searchResults = MutableStateFlow<List<FoodEntry>>(emptyList())

    val uiState: StateFlow<FoodLogUiState> = combine(
        _date,
        _date.flatMapLatest { getDailyProgress(it) },
        _searchQuery,
        _searchResults,
    ) { date, progress, query, results ->
        FoodLogUiState(
            selectedDate  = date,
            dailyProgress = progress,
            searchQuery   = query,
            searchResults = results,
            isSearching   = query.isNotBlank(),
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), FoodLogUiState())

    fun setDate(date: LocalDate) { _date.value = date }

    fun search(query: String) {
        _searchQuery.value = query
        if (query.isBlank()) { _searchResults.value = emptyList(); return }
        viewModelScope.launch {
            _searchResults.value = foodRepository.searchFoods(query)
        }
    }

    fun logFood(entry: FoodEntry) {
        viewModelScope.launch { logFoodUseCase(entry) }
    }

    fun deleteEntry(id: Long) {
        viewModelScope.launch { foodRepository.deleteEntry(id) }
    }
}
