plugins {
    id("kotlin")
    id("ksp")
    alias(libs.plugins.serialization)
}

dependencies {
    implementation(projects.util)
    implementation(libs.bundles.asm)
    implementation(libs.serialization.json)
}
