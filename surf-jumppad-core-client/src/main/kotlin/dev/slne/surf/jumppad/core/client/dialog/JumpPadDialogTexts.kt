package dev.slne.surf.jumppad.core.client.dialog

import dev.slne.surf.jumppad.core.client.i18n.JumpPadI18n
import dev.slne.surf.jumppad.core.client.pad.JumpPad
import dev.slne.surf.jumppad.core.client.pad.JumpPadPosition
import dev.slne.surf.jumppad.core.client.pad.JumpPadType
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.JoinConfiguration
import java.util.*

/**
 * Every piece of text the jump pad dialogs are built from, in one language.
 *
 * Dialogs themselves are platform specific, their wording is not. The sizes of the dialogs are in
 * the companion object.
 *
 * @param language the language the texts are rendered in
 */
class JumpPadDialogTexts(private val language: String) {
    private fun text(key: String, vararg placeholders: Pair<String, Any?>): Component =
        JumpPadI18n.translate(language, key, *placeholders)

    /**
     * The title of the jump pad management dialog.
     */
    val mainTitle: Component get() = text("main.title")

    /**
     * The title of the dialog listing every jump pad.
     */
    val listTitle: Component get() = text("list.title")

    /**
     * The title of the dialog asking which kind of jump pad to create.
     */
    val decideForTypeTitle: Component get() = text("choose-type.title")

    /**
     * The title of the dialog creating a jump pad.
     */
    val createTitle: Component get() = text("create.title")

    /**
     * The title of the dialog reporting a successful creation.
     */
    val createSuccessTitle: Component get() = text("create.success-title")

    /**
     * The title of the dialog reporting a failed creation.
     */
    val createFailTitle: Component get() = text("create.fail-title")

    /**
     * The body shown when no jump pad exists yet.
     */
    val emptyListBody: Component get() = text("list.empty")

    /**
     * The body of the dialog asking which kind of jump pad to create.
     */
    val decideForTypeBody: Component get() = text("choose-type.body")

    /**
     * The body reporting a successfully created jump pad.
     */
    val createSuccessBody: Component get() = text("create.success-body")

    /**
     * The body reporting that the typed values could not be used.
     */
    val invalidInputBody: Component get() = text("create.invalid-input")

    /**
     * The body of the jump pad management dialog.
     *
     * @param pads every currently registered jump pad
     * @return the body text
     */
    fun mainBody(pads: Collection<JumpPad>): Component =
        if (pads.isNotEmpty()) {
            text("main.body", "count" to pads.size, "statistics" to typeStatistics(pads))
        } else {
            text("main.body-empty", "count" to pads.size)
        }

    /**
     * The body of the dialog listing every jump pad.
     *
     * @param pads every currently registered jump pad
     * @return the body text
     */
    fun listBody(pads: Collection<JumpPad>): Component =
        text("list.body", "count" to pads.size, "statistics" to typeStatistics(pads))

    /**
     * The title of the dialog describing a single jump pad.
     *
     * @param pad the jump pad being described
     * @return the title text
     */
    fun infoTitle(pad: JumpPad): Component = text("info.title", "position" to blockPosition(pad.origin))

    /**
     * The body of the dialog describing a single jump pad.
     *
     * @param pad the jump pad being described
     * @param worldName the name of the world the jump pad is placed in, `null` if it is not loaded
     * @return the body text
     */
    fun infoBody(pad: JumpPad, worldName: String?): Component {
        val common = arrayOf(
            "position" to blockPosition(pad.origin),
            "uuid" to pad.uuid.toString(),
            "type" to pad.type.displayName(language),
            "world" to (worldName ?: text("info.unknown-world")),
            "area" to area(pad)
        )

        if (pad.type != JumpPadType.STATIC) {
            return text("info.body-boost", *common, "distance" to pad.distance)
        }

        val target = pad.targetLocation?.let { blockPosition(it) } ?: text("info.target-unconfigured")
        return text("info.body-static", *common, "target" to target)
    }

    /**
     * The title of the dialog deleting a jump pad.
     *
     * @param pad the jump pad being deleted
     * @return the title text
     */
    fun deleteTitle(pad: JumpPad): Component = text("delete.title", "position" to blockPosition(pad.origin))

    /**
     * The body of the dialog deleting a jump pad.
     *
     * @param pad the jump pad being deleted
     * @param worldName the name of the world the jump pad is placed in, `null` if it is not loaded
     * @return the body text
     */
    fun deleteBody(pad: JumpPad, worldName: String?): Component {
        val common = arrayOf(
            "uuid" to pad.uuid.toString(),
            "type" to pad.type.displayName(language),
            "position" to blockPosition(pad.origin),
            "world" to (worldName ?: text("info.unknown-world")),
            "area" to area(pad)
        )

        if (pad.type != JumpPadType.STATIC) {
            return text("delete.body-boost", *common, "distance" to pad.distance)
        }

        val target = pad.targetLocation?.let { blockPosition(it) } ?: text("dialog.target-unset")
        return text("delete.body-static", *common, "target" to target)
    }

    /**
     * The body of the dialog creating a jump pad.
     *
     * @param uuid the identifier the new jump pad will have
     * @return the body text
     */
    fun createBody(uuid: UUID): Component = text("create.body", "uuid" to uuid.toString())

    /**
     * The title of the dialog editing a jump pad.
     *
     * @param pad the jump pad being edited
     * @return the title text
     */
    fun editTitle(pad: JumpPad): Component = text("edit.title", "position" to blockPosition(pad.origin))

    /**
     * The title of the dialog reporting a failed edit.
     *
     * @param pad the jump pad being edited
     * @return the title text
     */
    fun editFailTitle(pad: JumpPad): Component =
        text("edit.fail-title", "position" to blockPosition(pad.origin))

    /**
     * The body of the dialog editing a jump pad.
     *
     * @param pad the jump pad being edited
     * @return the body text
     */
    fun editBody(pad: JumpPad): Component {
        val common = arrayOf(
            "uuid" to pad.uuid.toString(),
            "type" to pad.type.displayName(language),
            "area" to area(pad)
        )

        if (pad.type != JumpPadType.STATIC) {
            return text("edit.body-boost", *common, "distance" to pad.distance)
        }

        val target = pad.targetLocation?.let { blockPosition(it) } ?: text("dialog.target-unset")
        return text("edit.body-static", *common, "target" to target)
    }

    private fun area(pad: JumpPad) = "${pad.width}x${pad.length}"

    private fun typeStatistics(pads: Collection<JumpPad>): Component {
        val padsByType = pads.groupBy { it.type }

        val entries = JumpPadType.entries.mapNotNull { type ->
            val count = padsByType[type]?.size ?: 0
            if (count == 0) return@mapNotNull null

            text("dialog.statistics-entry", "type" to type.displayName(language), "count" to count)
        }

        return Component.join(JoinConfiguration.newlines(), entries)
    }

    companion object {
        /**
         * The width the jump pad management dialog renders its body with.
         */
        const val MAIN_BODY_WIDTH = 400

        /**
         * The width the dialog listing every jump pad renders its body with.
         */
        const val LIST_BODY_WIDTH = 400

        /**
         * The width the dialog without any jump pad renders its body with.
         */
        const val EMPTY_LIST_BODY_WIDTH = 300

        /**
         * The width the dialog describing a jump pad renders its body with.
         */
        const val INFO_BODY_WIDTH = 350

        /**
         * The width the dialog deleting a jump pad renders its body with.
         */
        const val DELETE_BODY_WIDTH = 300

        /**
         * The width the dialog asking which kind of jump pad to create renders its body with.
         */
        const val DECIDE_FOR_TYPE_BODY_WIDTH = 400

        /**
         * The width the dialog creating a jump pad renders its body with.
         */
        const val CREATE_BODY_WIDTH = 400

        /**
         * The width the dialog editing a jump pad renders its body with.
         */
        const val EDIT_BODY_WIDTH = 450

        /**
         * The width a dialog reporting a result renders its body with.
         */
        const val RESULT_BODY_WIDTH = 400

        /**
         * The number of columns the dialog listing every jump pad renders its entries in.
         */
        const val LIST_COLUMNS = 3

        /**
         * The width of a single entry in the dialog listing every jump pad.
         */
        const val LIST_BUTTON_WIDTH = 200

        /**
         * Renders the block coordinates of [position] the way the dialogs show them.
         *
         * @param position the position to render
         * @return the rendered coordinates
         */
        fun blockPosition(position: JumpPadPosition) =
            "${position.blockX} ${position.blockY} ${position.blockZ}"
    }
}
