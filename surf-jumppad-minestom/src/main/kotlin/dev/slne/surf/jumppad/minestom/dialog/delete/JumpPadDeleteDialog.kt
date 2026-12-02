package dev.slne.surf.jumppad.minestom.dialog.delete

import dev.slne.surf.api.minestom.dialog.base
import dev.slne.surf.api.minestom.dialog.builder.actionButton
import dev.slne.surf.api.minestom.dialog.dialog
import dev.slne.surf.api.minestom.dialog.type
import dev.slne.surf.jumppad.core.client.dialog.JumpPadButtonTexts
import dev.slne.surf.jumppad.core.client.dialog.JumpPadDialogTexts
import dev.slne.surf.jumppad.core.client.pad.JumpPad
import dev.slne.surf.jumppad.core.client.pad.service.JumpPadService
import dev.slne.surf.jumppad.minestom.dialog.view.JumpPadInfoDialog
import dev.slne.surf.jumppad.minestom.dialog.view.JumpPadListDialog
import net.minestom.server.dialog.Dialog

object JumpPadDeleteDialog {
    fun showDialog(language: String, pad: JumpPad): Dialog = dialog {
        base {
            val texts = JumpPadDialogTexts(language)
            title(texts.deleteTitle(pad))

            body {
                plainMessage(
                    texts.deleteBody(pad, pad.origin.worldKey.value()),
                    JumpPadDialogTexts.DELETE_BODY_WIDTH
                )
            }
        }

        type {
            confirmation(confirmButton(language, pad), backButton(language, pad))
        }
    }

    private fun backButton(language: String, pad: JumpPad) = actionButton {
        label(JumpPadButtonTexts(language).backLabel)
        tooltip(JumpPadButtonTexts(language).cancelTooltip)
        action {
            playerCallback {
                it.showDialog(JumpPadInfoDialog.showDialog(language, pad))
            }
        }
    }

    private fun confirmButton(language: String, pad: JumpPad) = actionButton {
        label(JumpPadButtonTexts(language).deleteLabel)
        tooltip(JumpPadButtonTexts(language).deleteConfirmTooltip)
        action {
            playerCallback {
                JumpPadService.deletePad(pad)
                it.showDialog(JumpPadListDialog.showDialog(language))
            }
        }
    }
}
