package com.example.lab3_parte2

import com.example.lab3_parte2.data.model.Note
import com.example.lab3_parte2.data.repository.NoteRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class NoteRepositoryTest {

    @Test
    fun addsANote() {
        val repository = NoteRepository()

        repository.addNote(Note(title = "Compras", content = "Pão e leite"))

        assertEquals(1, repository.notes.value.size)
        assertEquals("Compras", repository.notes.value.first().title)
    }

    @Test
    fun deletesANoteById() {
        val repository = NoteRepository()
        val note = Note(title = "Apagar", content = "Esta nota vai ser apagada")
        repository.addNote(note)

        repository.deleteNote(note.id)

        assertTrue(repository.notes.value.isEmpty())
    }
}
