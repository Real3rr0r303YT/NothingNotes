/*
 * NothingNotes – privacy-first notes for Android
 * Copyright (C) 2026 Real3rr0r303YT
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version. See the LICENSE file for details.
 */

package com.real3rr0r303yt.nothingnotes.data

import java.io.ByteArrayOutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

/**
 * Packs notes into a .zip with one Markdown file per note, readable by any editor
 * (Obsidian, Joplin, a text editor). The archive is plain text – it is not encrypted.
 */
object MarkdownBackup {

    fun build(notes: List<Note>): ByteArray {
        val used = HashSet<String>()
        val out = ByteArrayOutputStream()
        ZipOutputStream(out).use { zip ->
            notes.sortedBy { it.createdAt }.forEach { note ->
                zip.putNextEntry(ZipEntry(uniqueName(fileName(note.title), used)).apply { time = note.updatedAt })
                zip.write(markdown(note).toByteArray(Charsets.UTF_8))
                zip.closeEntry()
            }
        }
        return out.toByteArray()
    }

    internal fun markdown(note: Note): String =
        if (note.title.isBlank()) note.content else "# ${note.title.trim()}\n\n${note.content}"

    /** Keeps letters, digits, spaces, '-' and '_'; everything else that file systems dislike becomes '_'. */
    internal fun fileName(title: String): String {
        val base = title.trim().replace(Regex("[^\\p{L}\\p{N} _-]"), "_").replace(Regex("\\s+"), " ").take(60).trim()
        return base.ifEmpty { "Note" }
    }

    private fun uniqueName(base: String, used: MutableSet<String>): String {
        var name = "$base.md"
        var n = 2
        while (!used.add(name.lowercase())) name = "$base ($n).md".also { n++ }
        return name
    }
}
