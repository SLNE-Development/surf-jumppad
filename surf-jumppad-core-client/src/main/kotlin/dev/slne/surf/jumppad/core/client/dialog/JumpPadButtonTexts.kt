package dev.slne.surf.jumppad.core.client.dialog

import dev.slne.surf.jumppad.core.client.i18n.JumpPadI18n
import net.kyori.adventure.text.Component

/**
 * The labels and tooltips of the buttons the jump pad dialogs offer, in one language.
 *
 * @param language the language the texts are rendered in
 */
class JumpPadButtonTexts(private val language: String) {
    private fun text(name: String): Component = JumpPadI18n.translate(language, "button.$name")

    val createPadLabel: Component get() = text("create-pad-label")
    val createPadTooltip: Component get() = text("create-pad-tooltip")

    val showPadsLabel: Component get() = text("show-pads-label")
    val showPadsTooltip: Component get() = text("show-pads-tooltip")

    val closeLabel: Component get() = text("close-label")
    val closeTooltip: Component get() = text("close-tooltip")

    val backLabel: Component get() = text("back-label")
    val plainBackLabel: Component get() = text("plain-back-label")

    val backToMainTooltip: Component get() = text("back-to-main-tooltip")
    val backToMainMenuTooltip: Component get() = text("back-to-main-tooltip")
    val cancelTooltip: Component get() = text("cancel-tooltip")
    val backToCreationTooltip: Component get() = text("back-to-creation-tooltip")

    val createLabel: Component get() = text("create-label")
    val createFromListTooltip: Component get() = text("create-from-list-tooltip")
    val createConfirmTooltip: Component get() = text("create-confirm-tooltip")

    val cancelCreationLabel: Component get() = text("cancel-creation-label")
    val chooseTypeTooltip: Component get() = text("choose-type-tooltip")

    val teleportLabel: Component get() = text("teleport-label")
    val teleportTooltip: Component get() = text("teleport-tooltip")

    val editLabel: Component get() = text("edit-label")
    val editTooltip: Component get() = text("edit-tooltip")

    val deleteLabel: Component get() = text("delete-label")
    val deleteTooltip: Component get() = text("delete-tooltip")
    val deleteConfirmTooltip: Component get() = text("delete-tooltip")

    val viewLabel: Component get() = text("view-label")
    val viewTooltip: Component get() = text("view-tooltip")

    val saveLabel: Component get() = text("save-label")
    val saveTooltip: Component get() = text("save-tooltip")
}
