package com.example.studytimerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studytimerapp.viewmodel.TimerViewModel

class TimerActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TimerScreen(onBack = { finish() })
        }
    }
}

@Composable
fun TimerScreen(
    timerViewModel: TimerViewModel = viewModel(),
    onBack: () -> Unit
) {
    val isRunning = timerViewModel.isRunning
    val elapsedSeconds = timerViewModel.elapsedSeconds

    LaunchedEffect(isRunning) {
        if (isRunning) {
            while (true) {
                kotlinx.coroutines.delay(1000)
                timerViewModel.tick()
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Study Timer", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(48.dp))
        
        Text(
            text = formatTime(elapsedSeconds),
            style = MaterialTheme.typography.displayLarge
        )
        
        Spacer(Modifier.height(48.dp))

        if (!isRunning) {
            Button(
                onClick = { timerViewModel.startTimer() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Start Session")
            }
        } else {
            Button(
                onClick = { timerViewModel.stopTimer("General Study") },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Text("Stop Session")
            }
        }

        Spacer(Modifier.height(16.dp))
        TextButton(onClick = onBack) {
            Text("Back to Dashboard")
        }
    }
}

private fun formatTime(seconds: Long): String {
    val h = seconds / 3600
    val m = (seconds % 3600) / 60
    val s = seconds % 60
    return String.format("%02d:%02d:%02d", h, m, s)
}
