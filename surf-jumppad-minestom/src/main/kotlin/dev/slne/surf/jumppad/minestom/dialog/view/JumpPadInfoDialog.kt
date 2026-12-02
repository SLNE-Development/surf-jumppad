package dev.slne.surf.jumppad.minestom.dialog.view

import dev.slne.surf.api.minestom.dialog.base
import dev.slne.surf.api.minestom.dialog.builder.actionButton
import dev.slne.surf.api.minestom.dialog.dialog
import dev.slne.surf.api.minestom.dialog.type
import dev.slne.surf.jumppad.core.client.dialog.JumpPadButtonTexts
import dev.slne.surf.jumppad.core.client.dialog.JumpPadDialogTexts
import dev.slne.surf.jumppad.core.client.pad.JumpPad
import dev.slne.surf.jumppad.minestom.dialog.delete.JumpPadDeleteDialog
import dev.slne.surf.jumppad.minestom.dialog.edit.JumpPadEditDialog
import dev.slne.surf.jumppad.minestom.pad.instance
import dev.slne.surf.jumppad.minestom.pad.toPos
import net.minestom.server.dialog.Dialog

object JumpPadInfoDialog {
    fun showDialog(language: String, pad: JumpPad): Dialog = dialog {
        base {
            val texts = JumpPadDialogTexts(language)
            title(texts.infoTitle(pad))
            body {
                plainMessage(
                    texts.infoBody(pad, pad.origin.worldKey.value()),
                    JumpPadDialogTexts.INFO_BODY_WIDTH
                )
            }
        }
        type {
            multiAction {
                action(teleportButton(language, pad))
                action(editButton(language, pad))
                action(deleteButton(language, pad))

                columns(1)
                exitAction(backButton(language))
            }
        }
    }

    private fun backButton(language: String) = actionButton {
        label(JumpPadButtonTexts(language).backLabel)
        tooltip(JumpPadButtonTexts(language).cancelTooltip)
        action {
            playerCallback {
                it.showDialog(JumpPadListDialog.showDialog(language))
            }
        }
    }

    private fun deleteButton(language: String, pad: JumpPad) = actionButton {
        label(JumpPadButtonTexts(language).deleteLabel)
        tooltip(JumpPadButtonTexts(language).deleteTooltip)
        action {
            playerCallback {
                it.showDialog(JumpPadDeleteDialog.showDialog(language, pad))
            }
        }
    }

    internal fun teleportButton(language: String, pad: JumpPad) = actionButton {
        label(JumpPadButtonTexts(language).teleportLabel)
        tooltip(JumpPadButtonTexts(language).teleportTooltip)
        action {
            playerCallback { player ->
                val instance = pad.origin.instance() ?: return@playerCallback
                if (player.instance == instance) {
                    player.teleport(pad.origin.toPos())
                } else {
                    player.setInstance(instance, pad.origin.toPos())
                }
                player.closeDialog()
            }
        }
    }

    private fun editButton(language: String, pad: JumpPad) = actionButton {
        label(JumpPadButtonTexts(language).editLabel)
        tooltip(JumpPadButtonTexts(language).editTooltip)
        action {
            playerCallback {
                it.showDialog(JumpPadEditDialog.showDialog(language, pad))
            }
        }
    }
}
