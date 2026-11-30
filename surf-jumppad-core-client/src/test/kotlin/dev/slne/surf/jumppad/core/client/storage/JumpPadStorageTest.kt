package dev.slne.surf.jumppad.core.client.storage

import dev.slne.surf.jumppad.core.client.pad.JumpPad
import dev.slne.surf.jumppad.core.client.pad.JumpPadPosition
import dev.slne.surf.jumppad.core.client.pad.JumpPadType
import dev.slne.surf.jumppad.core.client.pad.service.JumpPadService
import kotlinx.coroutines.runBlocking
import net.kyori.adventure.key.Key
import net.kyori.adventure.nbt.BinaryTagIO
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.nio.file.Path
import java.util.UUID
import kotlin.test.assertEquals

class JumpPadStorageTest {
    @BeforeEach
    @AfterEach
    fun clearPads() {
        JumpPadService.clear()
    }

    @Test
    fun `preserves pads with missing worlds across a save`(@TempDir directory: Path) = runBlocking {
        val path = directory.resolve(JumpPadStorage.FILE_NAME)
        val loadedWorld = Key.key("test", "loaded")
        val missingWorld = Key.key("test", "missing")
        val origin = JumpPadPosition(loadedWorld, 0.0, 64.0, 0.0)
        val unavailablePosition = origin.copy(worldKey = missingWorld)
        val availablePad = JumpPad(UUID.randomUUID(), origin, JumpPadType.VERTICAL, 5, width = 1, length = 1)
        val missingOrigin = availablePad.copy(uuid = UUID.randomUUID(), origin = unavailablePosition)
        val missingTarget = availablePad.copy(
            uuid = UUID.randomUUID(),
            origin = origin.add(2.0, 0.0, 0.0),
            type = JumpPadType.STATIC,
            targetLocation = unavailablePosition
        )
        val storage = JumpPadStorage(path) { it == loadedWorld }
        listOf(availablePad, missingOrigin, missingTarget).forEach(JumpPadService::registerPad)
        storage.savePads()
        val originalTags = BinaryTagIO.reader().read(path)

        JumpPadService.clear()
        storage.loadPads()
        assertEquals(setOf(availablePad), JumpPadService.getPads().toSet())

        JumpPadService.deletePad(availablePad)
        storage.savePads()
        val savedTags = BinaryTagIO.reader().read(path)
        val skippedIds = setOf(missingOrigin.uuid.toString(), missingTarget.uuid.toString())
        assertEquals(skippedIds, savedTags.keySet())
        for (key in skippedIds) {
            assertEquals(originalTags.getCompound(key), savedTags.getCompound(key))
        }

        JumpPadStorage(path) { true }.loadPads()
        assertEquals(setOf(missingOrigin, missingTarget), JumpPadService.getPads().toSet())
    }
}
