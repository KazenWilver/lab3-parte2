package com.example.lab3_parte2.data.repository

import com.example.lab3_parte2.data.model.Note
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** Model (MVVM): guarda as notas em memória e avisa quem observa sempre que a lista muda. */
class NoteRepository {

    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    fun addNote(note: Note) {
        _notes.update { currentNotes -> currentNotes + note }
    }

    fun deleteNote(noteId: String) {
        _notes.update { currentNotes -> currentNotes.filter { it.id != noteId } }
    }

    companion object {
        /**
         * Um só repositório para toda a aplicação.
         * O ViewModel é destruído quando se sai do ecrã de notas, mas este objeto não,
         * por isso as notas continuam lá quando se volta.
         */
        val shared = NoteRepository()
    }
}
