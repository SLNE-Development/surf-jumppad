import dev.slne.surf.api.gradle.util.slneReleases

plugins {
    id("dev.slne.surf.api.gradle.minestom")
}

minestomPluginFile {
    main = "dev.slne.surf.jumppad.minestom.SurfJumpPadMinestomPlugin"
    authors = listOf("Jo_field")

    pluginDependencies {
        register("surf-core-minestom")
    }
}

dependencies {
    api(projects.surfJumppadCoreClient)
    compileOnly(libs.surf.core.api.minestom)
}

publishing {
    repositories {
        slneReleases()
    }
}
