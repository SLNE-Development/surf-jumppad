package dev.slne.surf.jumppad.core.client.i18n

import dev.slne.surf.core.i18n.TranslationFiles
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class TranslationFilesTest {
    @Test
    fun `translation files are valid`() {
        assertEquals(
            emptyList<String>(),
            TranslationFiles.problems(listOf(JumpPadI18n.NAMESPACE), javaClass.classLoader)
        )
    }
}
