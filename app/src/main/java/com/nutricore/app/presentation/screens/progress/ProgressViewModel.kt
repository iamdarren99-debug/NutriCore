package com.nutricore.app.presentation.screens.progress

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nutricore.app.domain.model.UiMode
import com.nutricore.app.domain.model.WeightTrend
import com.nutricore.app.domain.repository.UserRepository
import com.nutricore.app.domain.usecase.GetWeightTrendUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

enum class ProgressPeriod(val label: String, val days: Int) {
    WEEK("7d", 7), MONTH("30d", 30), THREE_MONTHS("90d", 90)
}

data class ProgressUiState(
    val selectedPeriod:   ProgressPeriod = ProgressPeriod.MONTH,
    val weightTrend:      WeightTrend?   = null,
    val showAdvancedCharts: Boolean      = false,
)

@HiltViewModel
class ProgressViewModel @Inject constructor(
    private val getWeightTrend: GetWeightTrendUseCase,
    private val userRepository: UserRepository,
) : ViewModel() {

    private val _period = MutableStateFlow(ProgressPeriod.MONTH)

    val uiState: StateFlow<ProgressUiState> = combine(
        _period,
        _period.flatMapLatest { getWeightTrend(it.days) },
        userRepository.getUiMode(),
    ) { period, trend, mode ->
        ProgressUiState(
            selectedPeriod   = period,
            weightTrend      = trend,
            showAdvancedCharts = mode == UiMode.ADVANCED,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ProgressUiState())

    fun setPeriod(period: ProgressPeriod) { _period.value = period }
}
