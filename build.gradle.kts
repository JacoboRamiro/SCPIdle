
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    // Serialización para las rutas tipadas. "apply false": aquí solo se declara;
    // se activa en app/build.gradle.kts.
    alias(libs.plugins.kotlin.serialization) apply false
}