package dev.slne.surf.jumppad.minestom.dialog.create

import dev.slne.surf.api.minestom.dialog.base
import dev.slne.surf.api.minestom.dialog.builder.actionButton
import dev.slne.surf.api.minestom.dialog.dialog
import dev.slne.surf.api.minestom.dialog.type
import dev.slne.surf.jumppad.core.client.dialog.JumpPadButtonTexts
import dev.slne.surf.jumppad.core.client.dialog.JumpPadDialogTexts
import dev.slne.surf.jumppad.core.client.pad.JumpPadType
import dev.slne.surf.jumppad.minestom.dialog.JumpPadMainDialog
import net.minestom.server.dialog.DialogActionButton

object DecideForTypeDialog {
    fun showDialog(language: String) = dialog {
        base {
            val texts = JumpPadDialogTexts(language)
            title(texts.decideForTypeTitle)

            body {
                plainMessage(
                    texts.decideForTypeBody,
                    JumpPadDialogTexts.DECIDE_FOR_TYPE_BODY_WIDTH
                )
            }
        }

        type {
            multiAction {
                JumpPadType.entries.forEach { type ->
                    action(createButton(language, type))
                }
                exitAction(backButton(language))
            }
        }
    }

    private fun backButton(language: String): DialogActionButton = actionButton {
        label(JumpPadButtonTexts(language).cancelCreationLabel)
        tooltip(JumpPadButtonTexts(language).backToMainTooltip)
        action {
            playerCallback {
                it.showDialog(JumpPadMainDialog.showDialog(language))
            }
        }
    }

    private fun createButton(language: String, type: JumpPadType): DialogActionButton = actionButton {
        label { append(type.displayName(language)) }
        tooltip(JumpPadButtonTexts(language).chooseTypeTooltip)
        action {
            playerCallback {
                it.showDialog(CreateJumpPadDialog.showDialog(language, it, type))
            }
        }
    }
}
