package com.real3rr0r303yt.nothingnotes.data

import java.io.ByteArrayInputStream
import java.util.zip.ZipInputStream
import org.junit.Assert.assertEquals
import org.junit.Test

class MarkdownBackupTest {

    private fun unzip(bytes: ByteArray): Map<String, String> {
        val files = linkedMapOf<String, String>()
        ZipInputStream(ByteArrayInputStream(bytes)).use { zip ->
            while (true) {
                val entry = zip.nextEntry ?: break
                files[entry.name] = zip.readBytes().toString(Charsets.UTF_8)
            }
        }
        return files
    }

    @Test fun `one markdown file per note with unique safe names`() {
        val notes = listOf(
            Note(1, "Einkauf: Äpfel/Birnen", "- [ ] Milch", createdAt = 1),
            Note(2, "einkauf: äpfel/birnen", "second", createdAt = 2),
            Note(3, "", "just text", createdAt = 3),
        )
        val files = unzip(MarkdownBackup.build(notes))
        assertEquals(listOf("Einkauf_ Äpfel_Birnen.md", "einkauf_ äpfel_birnen (2).md", "Note.md"), files.keys.toList())
        assertEquals("# Einkauf: Äpfel/Birnen\n\n- [ ] Milch", files["Einkauf_ Äpfel_Birnen.md"])
        assertEquals("just text", files["Note.md"])
    }

    @Test fun `empty list gives an empty archive`() {
        assertEquals(emptyMap<String, String>(), unzip(MarkdownBackup.build(emptyList())))
    }
}
