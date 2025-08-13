package com.example.tazake.samplecomposemvi.feature

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.flowWithLifecycle
import com.example.tazake.samplecomposemvi.R
import com.example.tazake.samplecomposemvi.ui.theme.SampleComposeMVITheme
import kotlinx.coroutines.flow.collectLatest

@Composable
fun MVIScreen(
    state: MVIState,
    viewModel: MVIViewModel,
    modifier: Modifier = Modifier
) {
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(lifecycleOwner, viewModel) {
        viewModel.uiEvent
            .flowWithLifecycle(lifecycleOwner.lifecycle)
            .collectLatest { event ->
                when (event) {
                    is MVIUIEvent.LoadData -> viewModel.loadData()
                    is MVIUIEvent.IncrementCounter -> viewModel.incrementCounter()
                    is MVIUIEvent.DecrementCounter -> viewModel.decrementCounter()
                    is MVIUIEvent.ResetCounter -> viewModel.resetCounter()
                    is MVIUIEvent.UpdateMessage -> viewModel.updateMessage(event.newMessage)
                    is MVIUIEvent.ClearError -> viewModel.clearError()
                }
            }
    }

    MVIScreen(
        state = state,
        onEvent = viewModel::sendUIEvent,
        modifier = modifier
    )
}

@Composable
private fun MVIScreen(
    state: MVIState,
    onEvent: (MVIUIEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    var inputText by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.app_title),
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = state.message.ifEmpty { stringResource(R.string.default_message) },
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
            }
        }

        if (state.dataLoadResult.isLoading) {
            CircularProgressIndicator()
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.counter_label, state.counter),
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { onEvent(MVIUIEvent.DecrementCounter) }
                    ) {
                        Text(stringResource(R.string.button_decrement))
                    }

                    Button(
                        onClick = { onEvent(MVIUIEvent.IncrementCounter) }
                    ) {
                        Text(stringResource(R.string.button_increment))
                    }

                    Button(
                        onClick = { onEvent(MVIUIEvent.ResetCounter) }
                    ) {
                        Text(stringResource(R.string.button_reset))
                    }
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = stringResource(R.string.message_update_title),
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    label = { Text(stringResource(R.string.new_message_label)) },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            onEvent(MVIUIEvent.UpdateMessage(inputText))
                            inputText = ""
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(stringResource(R.string.button_update_message))
                    }

                    Button(
                        onClick = { onEvent(MVIUIEvent.LoadData) },
                        modifier = Modifier.weight(1f),
                        enabled = !state.dataLoadResult.isLoading
                    ) {
                        Text(stringResource(R.string.button_load_data))
                    }
                }
            }
        }

        // データ読み込みエラー表示
        state.dataLoadResult.getErrorOrNull()?.let { error ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = stringResource(R.string.error_title),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = stringResource(
                            R.string.data_load_error,
                            error.message ?: "Unknown error"
                        ),
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { onEvent(MVIUIEvent.ClearError) }
                    ) {
                        Text(stringResource(R.string.button_clear_error))
                    }
                }
            }
        }

        // カウンターエラー表示
        state.counterError?.let { error ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = stringResource(R.string.error_title),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = stringResource(R.string.counter_negative_error),
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { onEvent(MVIUIEvent.ClearError) }
                    ) {
                        Text(stringResource(R.string.button_clear_error))
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MVIScreenPreview() {
    SampleComposeMVITheme {
        MVIScreen(
            state = MVIState(
                message = "プレビューメッセージ",
                counter = 5
            ),
            onEvent = {}
        )
    }
}
