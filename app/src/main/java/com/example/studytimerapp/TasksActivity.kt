package com.example.studytimerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studytimerapp.model.Priority
import com.example.studytimerapp.model.TaskModel
import com.example.studytimerapp.viewmodel.TaskUiState
import com.example.studytimerapp.viewmodel.TaskViewModel

class TasksActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { TasksScreen() }
    }
}

@Composable
fun TasksScreen(taskViewModel: TaskViewModel = viewModel()) {
    var showAddDialog by remember { mutableStateOf(false) }
    var editingTask by remember { mutableStateOf<TaskModel?>(null) }

    LaunchedEffect(Unit) { taskViewModel.loadTasks() }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddDialog = true },
                modifier = Modifier.testTag("add_task_fab")
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Task")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("My Tasks", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(16.dp))

            if (taskViewModel.uiState is TaskUiState.Error) {
                Text(
                    (taskViewModel.uiState as TaskUiState.Error).message,
                    color = MaterialTheme.colorScheme.error
                )
                Spacer(Modifier.height(8.dp))
            }

            if (taskViewModel.uiState is TaskUiState.Loading) {
                CircularProgressIndicator()
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(taskViewModel.tasks) { task ->
                    TaskRow(
                        task = task,
                        onToggle = { taskViewModel.toggleComplete(task) },
                        onEdit = { editingTask = task },
                        onDelete = { taskViewModel.deleteTask(task.id) }
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        TaskDialog(
            initialTitle = "",
            initialPriority = Priority.MEDIUM,
            initialCategory = "General",
            onDismiss = { showAddDialog = false },
            onSave = { title, priority, category ->
                taskViewModel.addTask(title, priority, category)
                showAddDialog = false
            }
        )
    }

    editingTask?.let { task ->
        TaskDialog(
            initialTitle = task.title,
            initialPriority = task.priority,
            initialCategory = task.category,
            onDismiss = { editingTask = null },
            onSave = { title, priority, category ->
                taskViewModel.updateTask(task.copy(title = title, priority = priority, category = category))
                editingTask = null
            }
        )
    }
}

@Composable
fun TaskRow(
    task: TaskModel,
    onToggle: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(checked = task.isCompleted, onCheckedChange = { onToggle() })
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp)
            ) {
                Text(
                    task.title,
                    style = MaterialTheme.typography.titleMedium,
                    textDecoration = if (task.isCompleted) TextDecoration.LineThrough else null
                )
                Text(
                    "${task.priority.name} • ${task.category}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            IconButton(onClick = onEdit) {
                Icon(Icons.Default.Edit, contentDescription = "Edit")
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete")
            }
        }
    }
}

@Composable
fun TaskDialog(
    initialTitle: String,
    initialPriority: Priority,
    initialCategory: String,
    onDismiss: () -> Unit,
    onSave: (String, Priority, String) -> Unit
) {
    var title by remember { mutableStateOf(initialTitle) }
    var priority by remember { mutableStateOf(initialPriority) }
    var category by remember { mutableStateOf(initialCategory) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initialTitle.isBlank()) "Add Task" else "Edit Task") },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    modifier = Modifier.fillMaxWidth().testTag("task_title_input")
                )
                Spacer(Modifier.height(8.dp))

                Text("Priority", style = MaterialTheme.typography.labelMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Priority.entries.forEach { p ->
                        FilterChip(
                            selected = priority == p,
                            onClick = { priority = p },
                            label = { Text(p.name) }
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = category,
                    onValueChange = { category = it },
                    label = { Text("Category") },
                    modifier = Modifier.fillMaxWidth().testTag("task_category_input")
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onSave(title.trim(), priority, category.trim()) },
                modifier = Modifier.testTag("task_save_button")
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}