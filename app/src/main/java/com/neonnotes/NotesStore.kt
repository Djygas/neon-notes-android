package com.neonnotes

import android.content.Context
import java.io.File

/** Локальное хранилище заметок: один JSON-файл в приватной директории приложения. */
class NotesStore(context: Context) {
    private val file: File = File(context.filesDir, FILE_NAME)

    fun load(): List<Note> {
        if (!file.exists()) return emptyList()
        return try {
            NoteSerializer.fromJson(file.readText(Charsets.UTF_8))
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun save(notes: List<Note>) {
        try {
            // Атомарная запись: сначала во временный файл, потом rename.
            val tmp = File(file.parentFile, "$FILE_NAME.tmp")
            tmp.writeText(NoteSerializer.toJson(notes), Charsets.UTF_8)
            if (!tmp.renameTo(file)) {
                file.writeText(NoteSerializer.toJson(notes), Charsets.UTF_8)
                tmp.delete()
            }
        } catch (e: Exception) {
            // В MVP не роняем UI из-за ошибки записи.
        }
    }

    companion object {
        private const val FILE_NAME = "notes.json"
    }
}
