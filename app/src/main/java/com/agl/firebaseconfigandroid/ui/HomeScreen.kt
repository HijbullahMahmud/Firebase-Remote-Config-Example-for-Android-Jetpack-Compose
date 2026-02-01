package com.agl.firebaseconfigandroid.ui

import android.os.Message
import android.widget.Button
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.agl.firebaseconfigandroid.ui.viewmodel.HomeViewModel

@Composable
fun HomeScreen (viewModel: HomeViewModel, modifier: Modifier = Modifier){
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.fillMaxSize()
    ){
        when {
            uiState.isLoading -> CircularProgressIndicator()
            uiState.error != null -> ErrorContent(message = uiState.error!!, onRetry = viewModel::retry)
            else -> SuccessContent(link = uiState.streamingLink)
        }
    }
}

@Composable
fun SuccessContent(link: String?) {
    Text(text = link ?: "Streaming link not found in Remote Config")
}

@Composable
fun ErrorContent(message: String, onRetry: ()-> Unit) {
    Text(text = "Error: $message")
    Button(onClick = onRetry){
        Text(   "Retry")
    }
}