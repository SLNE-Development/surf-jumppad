package dev.slne.surf.jumppad.core.client.pad

import dev.slne.surf.jumppad.core.client.i18n.JumpPadI18n
import net.kyori.adventure.key.Key
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.TextColor
import org.spongepowered.math.vector.Vector3d

private val EXPLOSION_PARTICLE = Key.key("explosion")
private val CLOUD_PARTICLE = Key.key("cloud")
private val WIND_BURST_SOUND = Key.key("entity.wind_charge.wind_burst")

/**
 * The kinds of jump pads and the behavior each of them launches players with.
 *
 * Effects are described by their key so that every platform can resolve them against its own
 * particle and sound types.
 *
 * @property translationKey the key of the name shown to players, without the namespace
 * @property displayColor the colour the name is shown in
 * @property particleEffect the particle spawned when a jump pad is triggered
 * @property particleBoostEffect the particle spawned along the flight path
 * @property sound the sound played when a jump pad is triggered
 * @property staticDirection the fixed launch direction, or `null` if the direction is derived
 */
enum class JumpPadType(
    val translationKey: String,
    val displayColor: TextColor,
    val particleEffect: Key,
    val particleBoostEffect: Key,
    val sound: Key,
    val staticDirection: Vector3d? = null
) {
    HORIZONTAL_NORTH(
        "type.horizontal-north",
        TextColor.color(52, 152, 219),
        EXPLOSION_PARTICLE,
        CLOUD_PARTICLE,
        WIND_BURST_SOUND,
        Vector3d(0.0, 0.0, -1.0)
    ),

    HORIZONTAL_EAST(
        "type.horizontal-east",
        TextColor.color(52, 152, 219),
        EXPLOSION_PARTICLE,
        CLOUD_PARTICLE,
        WIND_BURST_SOUND,
        Vector3d(1.0, 0.0, 0.0)
    ),

    HORIZONTAL_SOUTH(
        "type.horizontal-south",
        TextColor.color(52, 152, 219),
        EXPLOSION_PARTICLE,
        CLOUD_PARTICLE,
        WIND_BURST_SOUND,
        Vector3d(0.0, 0.0, 1.0)
    ),

    HORIZONTAL_WEST(
        "type.horizontal-west",
        TextColor.color(52, 152, 219),
        EXPLOSION_PARTICLE,
        CLOUD_PARTICLE,
        WIND_BURST_SOUND,
        Vector3d(-1.0, 0.0, 0.0)
    ),

    VERTICAL(
        "type.vertical",
        TextColor.color(46, 204, 113),
        EXPLOSION_PARTICLE,
        CLOUD_PARTICLE,
        WIND_BURST_SOUND,
        Vector3d(0.0, 1.0, 0.0)
    ),

    STATIC(
        "type.static",
        TextColor.color(3, 252, 198),
        EXPLOSION_PARTICLE,
        CLOUD_PARTICLE,
        WIND_BURST_SOUND
    ),

    PLAYER_DIRECTION(
        "type.player-direction",
        TextColor.color(230, 126, 34),
        EXPLOSION_PARTICLE,
        CLOUD_PARTICLE,
        WIND_BURST_SOUND
    ) {
        override fun getDirection(playerDirection: Vector3d): Vector3d {
            return Vector3d(playerDirection.x(), 0.0, playerDirection.z()).normalize()
        }
    };

    /**
     * Returns the name shown to players, in its colour.
     *
     * @param language the language to render the name in
     * @return the coloured name
     */
    fun displayName(language: String): Component =
        Component.text().color(displayColor).append(JumpPadI18n.translate(language, translationKey)).build()

    /**
     * Returns the direction a player is launched into.
     *
     * @param playerDirection the direction the player is currently looking at
     * @return the launch direction of this jump pad type
     */
    open fun getDirection(playerDirection: Vector3d): Vector3d {
        return staticDirection ?: Vector3d.ZERO
    }
}
