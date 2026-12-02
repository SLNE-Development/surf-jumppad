package dev.slne.surf.jumppad.core.client.dialog

import dev.slne.surf.jumppad.core.client.i18n.JumpPadI18n
import net.kyori.adventure.text.Component

/**
 * The labels of the input fields the jump pad dialogs offer, in one language.
 *
 * The keys and limits of the fields are in the companion object.
 *
 * @param language the language the labels are rendered in
 */
class JumpPadInputTexts(private val language: String) {
    private fun text(name: String): Component = JumpPadI18n.translate(language, "input.$name")

    val createLocationLabel: Component get() = text("create-location-label")
    val createTargetLocationLabel: Component get() = text("create-target-location-label")
    val createStrengthLabel: Component get() = text("create-strength-label")

    val editLocationLabel: Component get() = text("edit-location-label")
    val editTargetLocationLabel: Component get() = text("edit-target-location-label")
    val editStrengthLabel: Component get() = text("edit-strength-label")

    val boxLabel: Component get() = text("box-label")

    companion object {
        const val LOCATION_KEY = "pad_location"
        const val STRENGTH_KEY = "pad_strength"
        const val BOX_KEY = "pad_box"
        const val TARGET_LOCATION_KEY = "pad_target_location"

        /**
         * The width every input field and body of the creation and edit dialogs uses.
         */
        const val INPUT_WIDTH = 400

        /**
         * The smallest launch distance a jump pad can be configured with.
         */
        const val MIN_STRENGTH = 1.0

        /**
         * The largest launch distance a jump pad can be configured with.
         */
        const val MAX_STRENGTH = 200.0

        /**
         * The launch distance a jump pad falls back to when none could be read.
         */
        const val DEFAULT_STRENGTH = 10

        /**
         * The value the box field starts out with while creating a jump pad.
         */
        const val INITIAL_BOX = "3x3"

        /**
         * The value the target field starts out with while creating a jump pad.
         */
        const val INITIAL_TARGET_LOCATION = "X Y Z"
    }
}
