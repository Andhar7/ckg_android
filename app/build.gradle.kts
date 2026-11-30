// Release signing: read from local.properties (never committed). Keys: KEYSTORE_PATH, KEYSTORE_PASSWORD, KEY_ALIAS, KEY_PASSWORD
val localProps = rootProject.file("local.properties").takeIf { it.exists() }?.readLines() ?: emptyList()
fun localProp(key: String) = localProps.firstOrNull { it.startsWith("$key=") }?.substringAfter("=")
val releaseKeystore = localProp("KEYSTORE_PATH")

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.andrejkling.ckg"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.andhar7.ckgmyaspiration"
        minSdk = 26
        targetSdk = 37
        versionCode = 8
        versionName = "1.6"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        if (releaseKeystore != null) {
            create("release") {
                storeFile = file(releaseKeystore)
                storePassword = localProp("KEYSTORE_PASSWORD")
                keyAlias = localProp("KEY_ALIAS")
                keyPassword = localProp("KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            if (releaseKeystore != null) signingConfig = signingConfigs.getByName("release")
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }

    assetPacks += listOf(":sheets")

    // Debug builds also carry the exercise sheets, so a plain Run from Android Studio shows them.
    // Release builds get the sheets from the on-demand pack only.
    sourceSets {
        getByName("debug") {
            assets.srcDirs("../sheets/src/main/assets")
        }
    }
}

dependencies {
    implementation("com.google.android.play:asset-delivery:2.2.2")
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.core)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}