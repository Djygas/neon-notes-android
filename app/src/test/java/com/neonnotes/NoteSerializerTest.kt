package com.neonnotes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class NoteSerializerTest {

    @Test
    fun roundTrip_preservesNotes() {
        val notes = listOf(
            Note(1L, "Заголовок", "Текст заметки", 1000L),
            Note(2L, "Без заголовка", "", 2000L)
        )
        val json = NoteSerializer.toJson(notes)
        val restored = NoteSerializer.fromJson(json)

        assertEquals(2, restored.size)
        assertEquals("Заголовок", restored[0].title)
        assertEquals("Текст заметки", restored[0].body)
        assertEquals(1000L, restored[0].createdAt)
        assertEquals(2L, restored[1].id)
    }

    @Test
    fun fromJson_handlesBrokenData() {
        assertTrue(NoteSerializer.fromJson(null).isEmpty())
        assertTrue(NoteSerializer.fromJson("").isEmpty())
        assertTrue(NoteSerializer.fromJson("не json").isEmpty())
        assertTrue(NoteSerializer.fromJson("{}").isEmpty())
    }

    @Test
    fun fromJson_skipsEmptyNotes() {
        val json = """[{"id":1,"title":"","body":"","createdAt":0},{"id":2,"title":"A","body":"B","createdAt":5}]"""
        val notes = NoteSerializer.fromJson(json)
        assertEquals(1, notes.size)
        assertEquals(2L, notes[0].id)
    }
}
