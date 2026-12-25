package com.neonnotes

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class NotesViewModel(app: Application) : AndroidViewModel(app) {

    private val store = NotesStore(app)

    private val _notes = MutableStateFlow(store.load().sortedByDescending { it.createdAt })
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    private var nextId: Long = (_notes.value.maxOfOrNull { it.id } ?: 0L) + 1L

    fun add(title: String, body: String) {
        val t = title.trim()
        val b = body.trim()
        if (t.isEmpty() && b.isEmpty()) return
        val note = Note(
            id = nextId++,
            title = t.ifEmpty { "Без заголовка" },
            body = b,
            createdAt = System.currentTimeMillis()
        )
        _notes.value = listOf(note) + _notes.value
        store.save(_notes.value)
    }

    fun delete(id: Long) {
        _notes.value = _notes.value.filterNot { it.id == id }
        store.save(_notes.value)
    }
}
