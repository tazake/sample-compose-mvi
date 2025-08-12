package com.example.tazake.samplecomposemvi.feature

sealed class MVIUIEvent {
    object LoadData : MVIUIEvent()
    object IncrementCounter : MVIUIEvent()
    object DecrementCounter : MVIUIEvent()
    object ResetCounter : MVIUIEvent()
    data class UpdateMessage(val newMessage: String) : MVIUIEvent()
    object ClearError : MVIUIEvent()
}