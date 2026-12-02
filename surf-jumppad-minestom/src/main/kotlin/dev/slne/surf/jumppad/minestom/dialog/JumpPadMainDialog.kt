package dev.slne.surf.jumppad.minestom.dialog

import dev.slne.surf.api.minestom.dialog.base
import dev.slne.surf.api.minestom.dialog.builder.actionButton
import dev.slne.surf.api.minestom.dialog.dialog
import dev.slne.surf.api.minestom.dialog.type
import dev.slne.surf.jumppad.core.client.dialog.JumpPadButtonTexts
import dev.slne.surf.jumppad.core.client.dialog.JumpPadDialogTexts
import dev.slne.surf.jumppad.core.client.pad.service.JumpPadService
import dev.slne.surf.jumppad.minestom.dialog.create.DecideForTypeDialog
import dev.slne.surf.jumppad.minestom.dialog.view.JumpPadListDialog
import net.minestom.server.dialog.DialogActionButton

object JumpPadMainDialog {
    fun showDialog(language: String) = dialog {
        base {
            val pads = JumpPadService.getPads()
            val texts = JumpPadDialogTexts(language)
            title(texts.mainTitle)
            body {
                plainMessage(
                    texts.mainBody(pads),
                    JumpPadDialogTexts.MAIN_BODY_WIDTH
                )
            }
        }

        type {
            multiAction {
                action(createPadButton(language))
                action(showPadsButton(language))
                exitAction(exitButton(language))
            }
        }
    }

    private fun createPadButton(language: String): DialogActionButton = actionButton {
        label(JumpPadButtonTexts(language).createPadLabel)
        tooltip(JumpPadButtonTexts(language).createPadTooltip)
        action {
            playerCallback {
                it.showDialog(DecideForTypeDialog.showDialog(language))
            }
        }
    }

    internal fun showPadsButton(language: String): DialogActionButton = actionButton {
        label(JumpPadButtonTexts(language).showPadsLabel)
        tooltip(JumpPadButtonTexts(language).showPadsTooltip)
        action {
            playerCallback {
                it.showDialog(JumpPadListDialog.showDialog(language))
            }
        }
    }

    private fun exitButton(language: String): DialogActionButton = actionButton {
        label(JumpPadButtonTexts(language).closeLabel)
        tooltip(JumpPadButtonTexts(language).closeTooltip)
        action {
            playerCallback {
                it.closeDialog()
            }
        }
    }
}
