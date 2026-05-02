package com.nutricore.app.domain.repository

import com.nutricore.app.domain.model.MacroTargets
import com.nutricore.app.domain.model.UiMode
import com.nutricore.app.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUserProfile(): Flow<UserProfile>
    suspend fun updateProfile(profile: UserProfile)
    suspend fun setUiMode(mode: UiMode)
    fun getUiMode(): Flow<UiMode>
    fun getMacroTargets(): Flow<MacroTargets>
}
