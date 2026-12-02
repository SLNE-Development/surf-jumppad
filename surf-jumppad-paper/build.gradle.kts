import dev.slne.surf.api.gradle.util.registerRequired

plugins {
    id("dev.slne.surf.api.gradle.paper-plugin")
}

surfPaperPluginApi {
    mainClass("dev.slne.surf.jumppad.BukkitMain")
    authors.add("Jo_field")

    serverDependencies {
        registerRequired("surf-core-paper")
    }
}

paper {
    name = "surf-jumppad" // Avoid data loss after module split
}

dependencies {
    api(projects.surfJumppadCoreClient)
    compileOnly(libs.surf.core.api.paper)
}
