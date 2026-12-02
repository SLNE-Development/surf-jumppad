package dev.slne.surf.jumppad.minestom.dialog.create.results

import dev.slne.surf.api.minestom.dialog.base
import dev.slne.surf.api.minestom.dialog.builder.actionButton
import dev.slne.surf.api.minestom.dialog.dialog
import dev.slne.surf.api.minestom.dialog.type
import dev.slne.surf.jumppad.core.client.dialog.JumpPadButtonTexts
import dev.slne.surf.jumppad.core.client.dialog.JumpPadDialogTexts
import dev.slne.surf.jumppad.minestom.dialog.create.DecideForTypeDialog
import net.minestom.server.dialog.DialogActionButton

object JumpPadCreationFailResultDialog {
    fun showDialog(language: String) = dialog {
        base {
            val texts = JumpPadDialogTexts(language)
            title(texts.createFailTitle)

            body {
                plainMessage(
                    texts.invalidInputBody,
                    JumpPadDialogTexts.RESULT_BODY_WIDTH
                )
            }
        }

        type {
            notice(backButton(language))
        }
    }

    private fun backButton(language: String): DialogActionButton = actionButton {
        label(JumpPadButtonTexts(language).backLabel)
        tooltip(JumpPadButtonTexts(language).backToCreationTooltip)
        action {
            playerCallback {
                it.showDialog(DecideForTypeDialog.showDialog(language))
            }
        }
    }
}
