@file:Suppress("UnstableApiUsage")

package dev.slne.surf.jumppad.dialogs.create.results

import dev.slne.surf.api.paper.dialog.base
import dev.slne.surf.api.paper.dialog.builder.actionButton
import dev.slne.surf.api.paper.dialog.dialog
import dev.slne.surf.api.paper.dialog.type
import dev.slne.surf.jumppad.core.client.dialog.JumpPadButtonTexts
import dev.slne.surf.jumppad.core.client.dialog.JumpPadDialogTexts
import dev.slne.surf.jumppad.core.client.pad.JumpPad
import dev.slne.surf.jumppad.dialogs.JumpPadMainDialog
import dev.slne.surf.jumppad.dialogs.view.JumpPadInfoDialog
import io.papermc.paper.registry.data.dialog.ActionButton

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

    private fun backButton(language: String): ActionButton = actionButton {
        label(JumpPadButtonTexts(language).backLabel)
        tooltip(JumpPadButtonTexts(language).backToMainMenuTooltip)
        action {
            playerCallback {
                it.showDialog(JumpPadMainDialog.showDialog(language))
            }
        }
    }

    private fun teleportButton(language: String, pad: JumpPad): ActionButton = actionButton {
        label(JumpPadButtonTexts(language).viewLabel)
        tooltip(JumpPadButtonTexts(language).viewTooltip)
        action {
            playerCallback {
                it.showDialog(JumpPadInfoDialog.showDialog(language, pad))
            }
        }
    }
}
