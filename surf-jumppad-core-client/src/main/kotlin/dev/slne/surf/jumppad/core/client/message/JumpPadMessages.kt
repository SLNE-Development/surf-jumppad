package dev.slne.surf.jumppad.core.client.message

import dev.slne.surf.jumppad.core.client.i18n.JumpPadI18n
import net.kyori.adventure.dialog.DialogLike
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.event.ClickEvent

/**
 * The chat messages jump pads send to players.
 */
object JumpPadMessages {
    /**
     * Tells a player that the block they touched belongs to a jump pad and offers to show it.
     *
     * @param language the language of the player
     * @param infoDialog the dialog describing the jump pad
     * @return the message to send
     */
    fun padAtBlock(language: String, infoDialog: DialogLike): Component {
        val button = JumpPadI18n.translate(language, "message.here-button")
            .hoverEvent(JumpPadI18n.translate(language, "message.pad-at-block-hover"))
            .clickEvent(ClickEvent.callback { it.showDialog(infoDialog) })

        return JumpPadI18n.translate(language, "message.pad-at-block", "button" to button)
    }

    /**
     * Tells a player that there is no jump pad where they looked and offers the list of all of them.
     *
     * @param language the language of the player
     * @param listDialog the dialog listing every jump pad
     * @return the message to send
     */
    fun noPadAtBlock(language: String, listDialog: DialogLike): Component {
        val button = JumpPadI18n.translate(language, "message.here-button")
            .hoverEvent(JumpPadI18n.translate(language, "message.no-pad-at-block-hover"))
            .clickEvent(ClickEvent.callback { it.showDialog(listDialog) })

        return JumpPadI18n.translate(language, "message.no-pad-at-block", "button" to button)
    }
}
