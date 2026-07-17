package com.example.studytimerapp
import com.example.studytimerapp.viewmodel.AchievementViewModel
import com.example.studytimerapp.viewmodel.AchievementUiState
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

class AchievementActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AchievementScreen(onBack = { finish() })
        }
    }
}

@Composable
fun AchievementScreen(
    viewModel: AchievementViewModel = viewModel(),
    onBack: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.loadAchievements()
    }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("Achievements", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))

        if (viewModel.uiState is AchievementUiState.Error) {
            Text(
                (viewModel.uiState as AchievementUiState.Error).message,
                color = MaterialTheme.colorScheme.error
            )
            Spacer(Modifier.height(8.dp))
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(viewModel.achievements) { achievement ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            achievement.title,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            achievement.description,
                            style = MaterialTheme.typography.bodySmall
                        )
                        Text(
                            if (achievement.unlocked) "✅ Unlocked" else "🔒 Locked",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        TextButton(onClick = onBack) {
            Text("Back")
        }
    }
}