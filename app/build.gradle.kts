plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("org.jetbrains.kotlin.plugin.serialization") version "1.9.23" // Añadido para Ktor con Kotlinx Serialization
}

android {
    namespace = "com.itb.itemsapi"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.itb.itemsapi"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom)) // BOM gestiona las versiones de Compose
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3) // Restaurado: Material 3 gestionado por BOM

    // ViewModel - Para arquitectura MVVM
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.3")
    // Coroutines - Ktor y operaciones asíncronas
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.0")

    // Ktor Client Core
    implementation("io.ktor:ktor-client-core:2.3.12")
    // Ktor Client Engine (OkHttp es robusto para Android)
    implementation("io.ktor:ktor-client-okhttp:2.3.12")
    // Ktor Content Negotiation (para manejar JSON)
    implementation("io.ktor:ktor-client-content-negotiation:2.3.12")
    // Ktor Serialization con Kotlinx Serialization
    implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.12")
    // Kotlinx Serialization runtime (necesario para el plugin)
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.3")

    // Coil - Para cargar imágenes en Jetpack Compose
    implementation("io.coil-kt:coil-compose:2.6.0")

    // Navigation Compose - Para navegación entre pantallas Composable
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // Koin for Dependency Injection
    implementation("io.insert-koin:koin-android:3.5.6")
    implementation("io.insert-koin:koin-androidx-compose:3.5.6")

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom)) // BOM para test
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}