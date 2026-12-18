plugins {
    id("com.android.application")
}

android {
    namespace = "com.ryosoftware.dino"
    compileSdk = 37

    defaultConfig {
        applicationId = namespace

        minSdk = 26
        targetSdk = compileSdk

        versionCode = 1
        versionName = "1"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
