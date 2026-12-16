package com.example.lab3_parte2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab3_parte2.data.model.Note
import com.example.lab3_parte2.data.repository.NoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn

/**
 * ViewModel (MVVM): liga o ecrã ao repositório.
 * Guarda o texto que está a ser escrito e expõe a lista de notas como StateFlow.
 * Sobrevive a rotações de ecrã, por isso o texto escrito não se perde.
 */
class NotesViewModel(
    private val repository: NoteRepository = NoteRepository.shared
) : ViewModel() {

    val notes: StateFlow<List<Note>> = repository.notes
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    private val _noteTitle = MutableStateFlow("")
    val noteTitle: StateFlow<String> = _noteTitle.asStateFlow()

    private val _noteContent = MutableStateFlow("")
    val noteContent: StateFlow<String> = _noteContent.asStateFlow()

    fun updateNoteTitle(title: String) {
        _noteTitle.value = title
    }

    fun updateNoteContent(content: String) {
        _noteContent.value = content
    }

    /** Cria a nota com o texto escrito e limpa os campos. Ignora notas vazias. */
    fun saveNote() {
        val title = _noteTitle.value
        val content = _noteContent.value
        if (title.isBlank() && content.isBlank()) return

        repository.addNote(Note(title = title, content = content))
        clearInputFields()
    }

    fun deleteNote(noteId: String) {
        repository.deleteNote(noteId)
    }

    private fun clearInputFields() {
        _noteTitle.value = ""
        _noteContent.value = ""
    }
}
