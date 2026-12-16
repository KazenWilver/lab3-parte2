package com.example.lab3_parte2.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab3_parte2.ui.components.BackTopAppBar
import com.example.lab3_parte2.ui.components.NoteInput
import com.example.lab3_parte2.ui.components.NoteItem
import com.example.lab3_parte2.viewmodel.NotesViewModel

/**
 * Exercício 3 - View (MVVM): observa o estado do NotesViewModel e envia-lhe as ações do utilizador.
 * Este ecrã não tem lógica de dados; só desenha o que o ViewModel lhe dá.
 */
@Composable
fun NotesScreen(
    onBackClick: () -> Unit,
    viewModel: NotesViewModel = viewModel()
) {
    val notes by viewModel.notes.collectAsStateWithLifecycle()
    val noteTitle by viewModel.noteTitle.collectAsStateWithLifecycle()
    val noteContent by viewModel.noteContent.collectAsStateWithLifecycle()

    Scaffold(
        topBar = { BackTopAppBar(title = "Notas", onBackClick = onBackClick) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            NoteInput(
                title = noteTitle,
                onTitleChange = viewModel::updateNoteTitle,
                content = noteContent,
                onContentChange = viewModel::updateNoteContent,
                onSaveClick = viewModel::saveNote
            )

            HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))

            if (notes.isEmpty()) {
                Text(
                    text = "Ainda não há notas.",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(16.dp)
                )
            }

            LazyColumn(contentPadding = PaddingValues(vertical = 8.dp)) {
                items(items = notes, key = { it.id }) { note ->
                    NoteItem(
                        note = note,
                        onDeleteClick = { viewModel.deleteNote(note.id) }
                    )
                }
            }
        }
    }
}
