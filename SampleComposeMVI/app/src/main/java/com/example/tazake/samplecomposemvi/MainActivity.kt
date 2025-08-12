package com.example.tazake.samplecomposemvi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.tazake.samplecomposemvi.feature.MVIScreen
import com.example.tazake.samplecomposemvi.feature.MVIViewModel
import com.example.tazake.samplecomposemvi.ui.theme.SampleComposeMVITheme

class MainActivity : ComponentActivity() {
    
    private val viewModel: MVIViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val state by viewModel.state.collectAsState()
            
            SampleComposeMVITheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MVIScreen(
                        state = state,
                        onEvent = viewModel::handleUIEvent,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

