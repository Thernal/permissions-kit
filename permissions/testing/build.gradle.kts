plugins {
    alias(libs.plugins.permissionskit.compose)
    alias(libs.plugins.permissionskit.kmp.desktop)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                implementation(projects.permissions.api)
            }
        }
    }
}
