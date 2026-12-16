package com.example.lab3_parte2.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lab3_parte2.data.repository.TaskRepository
import com.example.lab3_parte2.ui.components.BackTopAppBar
import com.example.lab3_parte2.ui.components.TaskItem
import com.example.lab3_parte2.ui.theme.Lab3Parte2Theme

/** Exercício 2: ecrã inicial com boas-vindas e a lista de tarefas. */
@Composable
fun HomeScreen(
    onTaskClick: (taskId: Int) -> Unit,
    onSettingsClick: () -> Unit,
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            BackTopAppBar(
                title = "Gestão de Tarefas",
                onBackClick = onBackClick,
                actions = {
                    IconButton(onClick = onSettingsClick) {
                        Icon(imageVector = Icons.Default.Settings, contentDescription = "Definições")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(text = "Bem-vindo!", style = MaterialTheme.typography.headlineMedium)
                Text(
                    text = "Toque numa tarefa para ver os detalhes.",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            items(items = TaskRepository.tasks, key = { it.id }) { task ->
                TaskItem(task = task, onClick = { onTaskClick(task.id) })
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    Lab3Parte2Theme {
        HomeScreen(onTaskClick = {}, onSettingsClick = {}, onBackClick = {})
    }
}
