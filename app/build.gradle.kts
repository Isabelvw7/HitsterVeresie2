plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.hitster20"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.hitster20"
        minSdk = 26
        targetSdk = 34

        // Redirect URI placeholders voor Spotify SDK (vereist vanaf 2.0+)
        manifestPlaceholders += mapOf(
            "redirectSchemeName" to "yourapp",
            "redirectHostName" to "callback"
        )
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

repositories {
    google()
    mavenCentral()
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("androidx.browser:browser:1.5.0") // vereist door auth‑lib
    implementation("com.spotify.android:auth:2.1.2")
}
