plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.gms.google.services)
}

android {
    namespace = "com.example.airticket"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.airticket"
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

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.firebase.database)
    implementation("com.github.ismaeldivita:chip-navigation-bar:1.4.0")
    implementation(libs.recyclerview)
    implementation(libs.androidx.recyclerview)
    implementation(libs.glide)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    implementation(platform("com.google.firebase:firebase-bom:33.1.0"))
    implementation("com.google.firebase:firebase-messaging") // For Push Notifications
    implementation("com.google.firebase:firebase-analytics") // For Analytics

    // --- Supabase Network Tools for Java ---
    implementation("com.squareup.okhttp3:okhttp:4.12.0")      // For making HTTP requests
    implementation("com.google.code.gson:gson:2.10.1")        // For parsing JSON data

    // Room Database
    implementation("androidx.room:room-runtime:2.6.1")
    annotationProcessor("androidx.room:room-compiler:2.6.1")

    // WorkManager for background synchronization tasks
    implementation("androidx.work:work-runtime:2.9.0")

    // BCrypt for secure local password hashing
    implementation("org.mindrot:jbcrypt:0.4")
}
