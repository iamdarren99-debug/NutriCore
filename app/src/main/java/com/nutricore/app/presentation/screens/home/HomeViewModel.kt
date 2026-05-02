package com.nutricore.app.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nutricore.app.domain.model.*
import com.nutricore.app.domain.repository.StreakRepository
import com.nutricore.app.domain.repository.UserRepository
import com.nutricore.app.domain.repository.WaterRepository
import com.nutricore.app.domain.repository.WeightRepository
import com.nutricore.app.domain.usecase.GetDailyProgressUseCase
import com.nutricore.app.domain.usecase.GetWeightTrendUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

data class HomeUiState(
    val uiMode: UiMode = UiMode.SIMPLE,
    val dailyProgress: DailyProgress? = null,
    val streak: Streak = Streak(0, 0, null),
    val weightTrend: WeightTrend? = null,
    val isLoading: Boolean = true,
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getDailyProgress: GetDailyProgressUseCase,
    private val getWeightTrend: GetWeightTrendUseCase,
    private val userRepository: UserRepository,
    private val streakRepository: StreakRepository,
    private val waterRepository: WaterRepository,
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = combine(
        userRepository.getUiMode(),
        getDailyProgress(LocalDate.now()),
        streakRepository.getStreak(),
        getWeightTrend(90),
    ) { mode, progress, streak, trend ->
        HomeUiState(
            uiMode        = mode,
            dailyProgress = progress,
            streak        = streak,
            weightTrend   = trend,
            isLoading     = false,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())

    fun toggleUiMode() {
        viewModelScope.launch {
            val current = uiState.value.uiMode
            userRepository.setUiMode(if (current == UiMode.SIMPLE) UiMode.ADVANCED else UiMode.SIMPLE)
        }
    }

    fun addWater(amountMl: Int) {
        viewModelScope.launch {
            waterRepository.addWater(WaterEntry(amountMl = amountMl))
        }
    }
}
