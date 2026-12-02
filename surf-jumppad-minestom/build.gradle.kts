import dev.slne.surf.api.gradle.util.slneReleases

plugins {
    id("dev.slne.surf.api.gradle.minestom")
}

minestomPluginFile {
    main = "dev.slne.surf.jumppad.minestom.SurfJumpPadMinestomPlugin"
    authors = listOf("Jo_field")

    pluginDependencies {
        // surf-api's Minestom plugin pre-registers surf-core-minestom disabled (only withCoreMinestom(),
        // which resolves surf-core-api-*:+, enables it); replace it with a required dependency.
        remove(getByName("surf-core-minestom"))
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
