package dev.slne.surf.jumppad.minestom

import dev.slne.surf.api.minestom.plugin.SurfMinestomPlugin
import dev.slne.surf.jumppad.core.client.i18n.JumpPadI18n
import dev.slne.surf.jumppad.minestom.command.jumpPadCommand
import dev.slne.surf.jumppad.minestom.listener.JumpPadListener
import dev.slne.surf.jumppad.minestom.storage.StorageService

object SurfJumpPadMinestomPlugin : SurfMinestomPlugin() {
    override suspend fun onLoad() {
        JumpPadI18n.register(javaClass.classLoader)
        StorageService.loadPads()
    }

    override suspend fun onEnable() {
        jumpPadCommand()

        JumpPadListener.register(eventNode)
    }

    override suspend fun onDisable() {
        StorageService.savePads()
    }
}
