/*
 * NothingNotes – privacy-first notes for Android
 * Copyright (C) 2026 Real3rr0r303YT
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */

package com.real3rr0r303yt.nothingnotes.markdown

/** Word count and reading time for a note, ignoring Markdown syntax. */
object TextStats {
    /** Average silent reading speed used for the estimate. */
    const val WORDS_PER_MINUTE = 200

    private val SYNTAX = Regex("""^\s*(#{1,6}\s|>\s?|[-*+]\s(\[[ xX]]\s)?|\d+\.\s)""", RegexOption.MULTILINE)
    private val MARKS = Regex("""[*_~`]""")
    private val WORD = Regex("""[\p{L}\p{N}]+(['’\-][\p{L}\p{N}]+)*""")

    fun words(source: String): Int =
        WORD.findAll(MARKS.replace(SYNTAX.replace(source, ""), " ")).count()

    /** Whole minutes, at least 1 for any non-empty note. */
    fun readingMinutes(words: Int): Int = if (words == 0) 0 else maxOf(1, (words + WORDS_PER_MINUTE / 2) / WORDS_PER_MINUTE)
}
