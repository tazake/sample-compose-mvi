package com.example.tazake.samplecomposemvi.feature

data class MVIState(
    val message: String = "Hello Android!",
    val isLoading: Boolean = false,
    val counter: Int = 0,
    val errorMessage: String? = null
)