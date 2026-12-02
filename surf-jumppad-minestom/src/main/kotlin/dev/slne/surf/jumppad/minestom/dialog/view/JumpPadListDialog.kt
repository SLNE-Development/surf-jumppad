package dev.slne.surf.jumppad.minestom.dialog.view

import dev.slne.surf.api.core.util.toObjectSet
import dev.slne.surf.api.minestom.dialog.base
import dev.slne.surf.api.minestom.dialog.builder.actionButton
import dev.slne.surf.api.minestom.dialog.dialog
import dev.slne.surf.api.minestom.dialog.type
import dev.slne.surf.jumppad.core.client.dialog.JumpPadButtonTexts
import dev.slne.surf.jumppad.core.client.dialog.JumpPadDialogTexts
import dev.slne.surf.jumppad.core.client.pad.JumpPad
import dev.slne.surf.jumppad.core.client.pad.service.JumpPadService
import dev.slne.surf.jumppad.minestom.dialog.JumpPadMainDialog
import dev.slne.surf.jumppad.minestom.dialog.create.DecideForTypeDialog
import net.minestom.server.dialog.Dialog

object JumpPadListDialog {
    fun showDialog(language: String): Dialog {
        val pads = JumpPadService.getPads()
        val texts = JumpPadDialogTexts(language)

        val dialogList = buildPadDialogList(language, pads)
        if (dialogList.isEmpty()) {
            return dialog {
                base {
                    title(texts.listTitle)
                    body {
                        plainMessage(
                            texts.emptyListBody,
                            JumpPadDialogTexts.EMPTY_LIST_BODY_WIDTH
                        )
                    }
                }
                type {
                    confirmation(createButton(language), backButton(language))
                }
            }
        }

        return dialog {
            base {
                title(texts.listTitle)

                body {
                    plainMessage(
                        texts.listBody(pads),
                        JumpPadDialogTexts.LIST_BODY_WIDTH
                    )
                }
            }

            type {
                dialogList {
                    addAll(dialogList)
                    buttonWidth(JumpPadDialogTexts.LIST_BUTTON_WIDTH)
                    columns(JumpPadDialogTexts.LIST_COLUMNS)
                    exitAction(backButton(language))
                }
            }
        }
    }

    private fun buildPadDialogList(language: String, pads: Collection<JumpPad>) =
        pads.map { JumpPadInfoDialog.showDialog(language, it) }.toObjectSet()

    private fun backButton(language: String) = actionButton {
        label(JumpPadButtonTexts(language).backLabel)
        tooltip(JumpPadButtonTexts(language).backToMainTooltip)
        action {
            playerCallback {
                it.showDialog(JumpPadMainDialog.showDialog(language))
            }
        }
    }

    private fun createButton(language: String) = actionButton {
        label(JumpPadButtonTexts(language).createLabel)
        tooltip(JumpPadButtonTexts(language).createFromListTooltip)
        action {
            playerCallback {
                it.showDialog(DecideForTypeDialog.showDialog(language))
            }
        }
    }
}
