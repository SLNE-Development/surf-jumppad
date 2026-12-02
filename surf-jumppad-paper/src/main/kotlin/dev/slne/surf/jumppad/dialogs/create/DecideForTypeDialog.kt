@file:Suppress("UnstableApiUsage")

package dev.slne.surf.jumppad.dialogs.create

import dev.slne.surf.api.paper.dialog.base
import dev.slne.surf.api.paper.dialog.builder.actionButton
import dev.slne.surf.api.paper.dialog.dialog
import dev.slne.surf.api.paper.dialog.type
import dev.slne.surf.jumppad.core.client.dialog.JumpPadButtonTexts
import dev.slne.surf.jumppad.core.client.dialog.JumpPadDialogTexts
import dev.slne.surf.jumppad.core.client.pad.JumpPadType
import dev.slne.surf.jumppad.dialogs.JumpPadMainDialog
import io.papermc.paper.registry.data.dialog.ActionButton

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

                    val button = createButton(language, type)
                    action(button)
                }
                exitAction(backButton(language))
            }
        }
    }

    private fun backButton(language: String): ActionButton = actionButton {
        label(JumpPadButtonTexts(language).cancelCreationLabel)
        tooltip(JumpPadButtonTexts(language).backToMainTooltip)
        action {
            playerCallback {
                it.showDialog(JumpPadMainDialog.showDialog(language))
            }
        }
    }

    private fun createButton(language: String, type: JumpPadType): ActionButton = actionButton {
        label { append(type.displayName(language)) }
        tooltip(JumpPadButtonTexts(language).chooseTypeTooltip)
        action {
            playerCallback {
                it.showDialog(CreateJumpPadDialog.showDialog(language, it, type))
            }
        }
    }
}
