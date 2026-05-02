package com.nutricore.app.presentation.screens.aiscan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nutricore.app.domain.model.*
import com.nutricore.app.domain.usecase.ProcessAIScanUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class AIScanState {
    object Idle       : AIScanState()
    object Capturing  : AIScanState()
    object Analyzing  : AIScanState()
    data class Review(
        val scanResult: AIScanResult,
        val editedItems: List<EditableDetectedItem>,
    ) : AIScanState()
    object Saving     : AIScanState()
    data class Error(val message: String) : AIScanState()
    object Success    : AIScanState()
}

data class EditableDetectedItem(
    val original: DetectedFoodItem,
    val editedName: String        = original.name,
    val editedPortionSize: Float  = original.estimatedPortionSize,
    val editedPortionUnit: String = original.estimatedPortionUnit,
    val isIncluded: Boolean       = true,
)

@HiltViewModel
class AIScanViewModel @Inject constructor(
    private val processAIScanUseCase: ProcessAIScanUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow<AIScanState>(AIScanState.Idle)
    val state: StateFlow<AIScanState> = _state.asStateFlow()

    var selectedMealType: MealType = MealType.LUNCH

    fun onImageCaptured(imageUri: String) {
        viewModelScope.launch {
            _state.value = AIScanState.Analyzing
            runCatching { processAIScanUseCase.analyze(imageUri) }
                .onSuccess { result ->
                    _state.value = AIScanState.Review(
                        scanResult  = result,
                        editedItems = result.detectedItems.map { EditableDetectedItem(it) },
                    )
                }
                .onFailure { _state.value = AIScanState.Error(it.message ?: "Analysis failed") }
        }
    }

    fun updateItemName(index: Int, name: String) = updateItem(index) { copy(editedName = name) }
    fun updateItemPortion(index: Int, size: Float) = updateItem(index) { copy(editedPortionSize = size) }
    fun updateItemUnit(index: Int, unit: String) = updateItem(index) { copy(editedPortionUnit = unit) }
    fun toggleItemIncluded(index: Int) = updateItem(index) { copy(isIncluded = !isIncluded) }

    private fun updateItem(index: Int, transform: EditableDetectedItem.() -> EditableDetectedItem) {
        val current = _state.value as? AIScanState.Review ?: return
        _state.value = current.copy(editedItems = current.editedItems.toMutableList().also {
            it[index] = it[index].transform()
        })
    }

    fun confirmAndSave() {
        val review = _state.value as? AIScanState.Review ?: return
        viewModelScope.launch {
            _state.value = AIScanState.Saving
            val corrections = review.editedItems
                .filter { it.isIncluded }
                .map { item ->
                    CorrectedMeal(
                        originalScanId       = review.scanResult.id,
                        correctedName        = item.editedName,
                        correctedPortionSize = item.editedPortionSize,
                        correctedPortionUnit = item.editedPortionUnit,
                        correctedNutrition   = item.original.nutrition,
                    )
                }
            runCatching {
                processAIScanUseCase.confirmAndLog(review.scanResult, selectedMealType, corrections)
            }
                .onSuccess { _state.value = AIScanState.Success }
                .onFailure { _state.value = AIScanState.Error(it.message ?: "Save failed") }
        }
    }

    fun retake() { _state.value = AIScanState.Idle }
    fun reset()  { _state.value = AIScanState.Idle }
}
