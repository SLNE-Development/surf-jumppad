package dev.slne.surf.jumppad.minestom.dialog.create.results

import dev.slne.surf.api.minestom.dialog.base
import dev.slne.surf.api.minestom.dialog.builder.actionButton
import dev.slne.surf.api.minestom.dialog.dialog
import dev.slne.surf.api.minestom.dialog.type
import dev.slne.surf.jumppad.core.client.dialog.JumpPadButtonTexts
import dev.slne.surf.jumppad.core.client.dialog.JumpPadDialogTexts
import dev.slne.surf.jumppad.core.client.pad.JumpPad
import dev.slne.surf.jumppad.minestom.dialog.JumpPadMainDialog
import dev.slne.surf.jumppad.minestom.dialog.view.JumpPadInfoDialog
import net.minestom.server.dialog.DialogActionButton

object JumpPadCreateSuccessDialog {
    fun showDialog(language: String, pad: JumpPad) = dialog {
        base {
            val texts = JumpPadDialogTexts(language)
            title(texts.createSuccessTitle)

            body {
                plainMessage(
                    texts.createSuccessBody,
                    JumpPadDialogTexts.RESULT_BODY_WIDTH
                )
            }
        }

        type {
            confirmation(teleportButton(language, pad), backButton(language))
        }
    }

    private fun backButton(language: String): DialogActionButton = actionButton {
        label(JumpPadButtonTexts(language).backLabel)
        tooltip(JumpPadButtonTexts(language).backToMainMenuTooltip)
        action {
            playerCallback {
                it.showDialog(JumpPadMainDialog.showDialog(language))
            }
        }
    }

    private fun teleportButton(language: String, pad: JumpPad): DialogActionButton = actionButton {
        label(JumpPadButtonTexts(language).viewLabel)
        tooltip(JumpPadButtonTexts(language).viewTooltip)
        action {
            playerCallback {
                it.showDialog(JumpPadInfoDialog.showDialog(language, pad))
            }
        }
    }
}
