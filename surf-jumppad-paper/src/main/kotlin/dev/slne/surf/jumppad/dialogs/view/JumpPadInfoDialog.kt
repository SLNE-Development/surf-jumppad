@file:Suppress("UnstableApiUsage")

package dev.slne.surf.jumppad.dialogs.view

import dev.slne.surf.api.paper.dialog.base
import dev.slne.surf.api.paper.dialog.builder.actionButton
import dev.slne.surf.api.paper.dialog.dialog
import dev.slne.surf.api.paper.dialog.type
import dev.slne.surf.jumppad.core.client.dialog.JumpPadButtonTexts
import dev.slne.surf.jumppad.core.client.dialog.JumpPadDialogTexts
import dev.slne.surf.jumppad.core.client.pad.JumpPad
import dev.slne.surf.jumppad.dialogs.delete.JumpPadDeleteDialog
import dev.slne.surf.jumppad.dialogs.edit.JumpPadEditDialog
import dev.slne.surf.jumppad.pad.toLocation
import dev.slne.surf.jumppad.pad.world
import io.papermc.paper.dialog.Dialog

object JumpPadInfoDialog {
    fun showDialog(language: String, pad: JumpPad): Dialog = dialog {
        base {
            val texts = JumpPadDialogTexts(language)
            title(texts.infoTitle(pad))
            body {
                plainMessage(
                    texts.infoBody(pad, pad.origin.world()?.name),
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
            playerCallback {
                val origin = pad.origin.toLocation() ?: return@playerCallback
                it.teleportAsync(origin)
                it.closeDialog()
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
