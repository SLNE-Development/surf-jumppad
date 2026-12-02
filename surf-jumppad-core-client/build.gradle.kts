import dev.slne.surf.api.gradle.util.slneReleases

plugins {
    id("dev.slne.surf.api.gradle.core")
}

dependencies {
    compileOnly(libs.surf.core.api.common)
    testImplementation(libs.surf.core.api.common)
    testImplementation(libs.surf.core.i18n)
}

publishing {
    repositories {
        slneReleases()
    }
}

sourceSets.test {
    compileClasspath += sourceSets.main.get().compileClasspath
    runtimeClasspath += sourceSets.main.get().compileClasspath
}