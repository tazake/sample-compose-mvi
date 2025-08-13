package com.example.tazake.samplecomposemvi.feature

data class MVIState(
    val message: String = "",
    val dataLoadResult: DataLoadResult<String> = DataLoadResult.Idle,
    val counter: Int = 0,
    val counterError: String? = null
)