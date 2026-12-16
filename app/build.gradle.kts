plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("kotlin-parcelize")
}

android {
    namespace = "com.chethan616.filemanager"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.chethan616.filemanager"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        vectorDrawables.useSupportLibrary = true
    }

    signingConfigs {
        create("debugConfig") {
            storeFile = file(System.getProperty("user.home") + "/.android/debug.keystore")
            storePassword = "android"
            keyAlias = "androiddebugkey"
            keyPassword = "android"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
        debug {
            signingConfig = signingConfigs.getByName("debugConfig")
        }
    }
    
    packagingOptions {
        resources.excludes += "META-INF/*"
    }
    
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.5"
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2023.08.00")
    val material3 = "androidx.compose.material3:material3"
    val activityCompose = "androidx.activity:activity-compose:1.9.0"
    val lifecycleRuntime = "androidx.lifecycle:lifecycle-runtime-compose:2.7.0"
    val windowInsets = "androidx.window:window:1.2.0"
    val coreKtx = "androidx.core:core-ktx:1.12.0"
    val constraintLayout = "androidx.constraintlayout:constraintlayout-compose:1.1.0"
    val serialization = "org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.3"
    val coill = "io.coil-kt:coil-compose:2.5.0"

    implementation(composeBom)
    implementation(material3)
    implementation(activityCompose)
    implementation(lifecycleRuntime)
    implementation(windowInsets)
    implementation(coreKtx)
    implementation(constraintLayout)
    implementation(serialization)
    implementation(coill)
    implementation(project(":backdrop"))

    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
    androidTestImplementation("androidx.compose.ui:ui-test-junit4:1.7.2")
    debugImplementation("androidx.compose.ui:ui-tooling:1.7.2")
    debugImplementation("androidx.compose.ui:ui-tooling-preview:1.7.2")
}