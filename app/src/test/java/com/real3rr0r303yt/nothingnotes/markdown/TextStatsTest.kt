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

import org.junit.Assert.assertEquals
import org.junit.Test

class TextStatsTest {

    @Test
    fun `markdown syntax is not counted`() {
        assertEquals(7, TextStats.words("# Shopping list\n- [ ] buy **fresh** milk\n> don’t forget"))
    }

    @Test
    fun `numbers and hyphenated words count once`() {
        assertEquals(3, TextStats.words("1. check e-mail 42"))
    }

    @Test
    fun `empty note has no words`() {
        assertEquals(0, TextStats.words("  \n# \n- "))
    }

    @Test
    fun `reading time rounds to whole minutes`() {
        assertEquals(0, TextStats.readingMinutes(0))
        assertEquals(1, TextStats.readingMinutes(12))
        assertEquals(2, TextStats.readingMinutes(350))
    }
}
