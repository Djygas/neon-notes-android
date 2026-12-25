package com.neonnotes

import org.json.JSONArray
import org.json.JSONObject

/**
 * Заметка. Хранится в JSON-файле в filesDir/notes.json.
 * id — монотонный счётчик (не UUID): сортировка по порядку добавления.
 */
data class Note(
    val id: Long,
    val title: String,
    val body: String,
    val createdAt: Long
)

object NoteSerializer {
    /** Сериализация списка заметок в JSON-строку. */
    fun toJson(notes: List<Note>): String {
        val arr = JSONArray()
        for (n in notes) {
            val o = JSONObject()
            o.put("id", n.id)
            o.put("title", n.title)
            o.put("body", n.body)
            o.put("createdAt", n.createdAt)
            arr.put(o)
        }
        return arr.toString()
    }

    /** Десериализация. Битые/чужие данные не роняют приложение — возвращаем пустой список. */
    fun fromJson(json: String?): List<Note> {
        if (json.isNullOrBlank()) return emptyList()
        return try {
            val arr = JSONArray(json)
            val out = ArrayList<Note>(arr.length())
            for (i in 0 until arr.length()) {
                val o = arr.optJSONObject(i) ?: continue
                val title = o.optString("title", "")
                val body = o.optString("body", "")
                if (title.isEmpty() && body.isEmpty()) continue
                out.add(
                    Note(
                        id = o.optLong("id", i.toLong()),
                        title = title,
                        body = body,
                        createdAt = o.optLong("createdAt", 0L)
                    )
                )
            }
            out
        } catch (e: Exception) {
            emptyList()
        }
    }
}
