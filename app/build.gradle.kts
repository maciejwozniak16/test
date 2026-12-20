plugins {
    id("com.android.application")
}

android {
    namespace = "pl.magazyn.kompletacja"
    compileSdk = 35

    defaultConfig {
        applicationId = "pl.magazyn.kompletacja"
        minSdk = 26          // Android 8.0 i nowsze
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    lint {
        abortOnError = false
        checkReleaseBuilds = false
    }
}
