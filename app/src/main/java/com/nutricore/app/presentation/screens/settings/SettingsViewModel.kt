package com.nutricore.app.presentation.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nutricore.app.domain.model.UiMode
import com.nutricore.app.domain.model.UserProfile
import com.nutricore.app.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val userRepository: UserRepository,
) : ViewModel() {

    val profile: StateFlow<UserProfile> = userRepository.getUserProfile()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UserProfile())

    fun setUiMode(mode: UiMode) {
        viewModelScope.launch { userRepository.setUiMode(mode) }
    }

    fun updateCalorieTarget(target: Int) {
        viewModelScope.launch {
            userRepository.updateProfile(profile.value.copy(dailyCalorieTarget = target))
        }
    }

    fun updateAdaptiveCalories(enabled: Boolean) {
        viewModelScope.launch {
            userRepository.updateProfile(profile.value.copy(useAdaptiveCalories = enabled))
        }
    }

    fun updateProfile(updated: UserProfile) {
        viewModelScope.launch { userRepository.updateProfile(updated) }
    }
}
