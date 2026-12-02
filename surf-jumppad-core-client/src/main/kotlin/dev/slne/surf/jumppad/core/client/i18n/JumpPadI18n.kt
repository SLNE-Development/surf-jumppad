package dev.slne.surf.jumppad.core.client.i18n

import dev.slne.surf.api.core.util.logger
import dev.slne.surf.core.api.i18n.SurfTranslationsApi
import dev.slne.surf.core.api.i18n.TranslationRegistration
import net.kyori.adventure.audience.Audience
import net.kyori.adventure.text.Component

/**
 * The texts of jump pads, rendered through surf-core's translations.
 *
 * Every key lives in the namespace [NAMESPACE] (`i18n/jumppad/<language>.yml` of this module).
 */
object JumpPadI18n {
    /**
     * The translation namespace of jump pads and the first part of every key.
     */
    const val NAMESPACE = "jumppad"

    private val log = logger()

    /**
     * Registers the jump pad texts with surf-core. Call once while the plugin loads.
     *
     * @param classLoader the class loader of the plugin, which ships the text files
     */
    fun register(classLoader: ClassLoader) {
        when (val result = SurfTranslationsApi.registerTranslations(NAMESPACE, classLoader)) {
            is TranslationRegistration.Registered ->
                result.warnings.forEach { log.atWarning().log("Translation problem: %s", it) }

            else -> log.atSevere().log("Translations of %s not registered: %s", NAMESPACE, result)
        }
    }

    /**
     * Returns the language [audience] reads texts in.
     *
     * @param audience the receiver of the texts
     * @return the language code, `de` or `en`
     */
    fun language(audience: Audience): String = SurfTranslationsApi.language(audience)

    /**
     * Renders the jump pad text [key] in [language].
     *
     * @param language the language to render in
     * @param key the key without the namespace, e.g. `button.close-label`
     * @param placeholders the values of the text's placeholders
     * @return the rendered text
     */
    fun translate(language: String, key: String, vararg placeholders: Pair<String, Any?>): Component =
        SurfTranslationsApi.translate(language, "$NAMESPACE.$key", *placeholders)
}
