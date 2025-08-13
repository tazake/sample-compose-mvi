package com.example.tazake.samplecomposemvi.feature

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MVIViewModel : ViewModel() {

    private val _state = MutableStateFlow(MVIState())
    val state: StateFlow<MVIState> = _state.asStateFlow()
    
    private val _uiEvent = MutableSharedFlow<MVIUIEvent>()
    val uiEvent: SharedFlow<MVIUIEvent> = _uiEvent.asSharedFlow()
    
    fun sendUIEvent(event: MVIUIEvent) {
        viewModelScope.launch {
            _uiEvent.emit(event)
        }
    }

    fun loadData() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, errorMessage = null)
            try {
                delay(2000)
                _state.value = _state.value.copy(
                    isLoading = false,
                    message = "データを読み込みました！"
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    errorMessage = "データ読み込みに失敗しました: ${e.message}"
                )
            }
        }
    }

    fun incrementCounter() {
        _state.value = _state.value.copy(
            counter = _state.value.counter + 1,
            errorMessage = null
        )
    }

    fun decrementCounter() {
        if (_state.value.counter > 0) {
            _state.value = _state.value.copy(
                counter = _state.value.counter - 1,
                errorMessage = null
            )
        } else {
            _state.value = _state.value.copy(
                errorMessage = "カウンターは0以下にできません"
            )
        }
    }

    fun resetCounter() {
        _state.value = _state.value.copy(
            counter = 0,
            errorMessage = null
        )
    }

    fun updateMessage(newMessage: String) {
        _state.value = _state.value.copy(
            message = newMessage,
            errorMessage = null
        )
    }

    fun clearError() {
        _state.value = _state.value.copy(errorMessage = null)
    }
}