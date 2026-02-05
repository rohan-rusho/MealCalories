plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.lg.bad.guys.at.high.school.gangsters"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.lg.bad.guys.at.high.school.gangsters"
        minSdk = 24
        targetSdk = 36
        versionCode = 7
        versionName = "1.7.1"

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
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}