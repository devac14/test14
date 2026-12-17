plugins {
    alias(libs.plugins.android.library)
    kotlin("android")
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.example.androidjetpackt.pagination3"
    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    buildFeatures {
        compose = true
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11
    }
}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

    // Compose version management
    implementation(platform(libs.androidx.compose.bom))

    // Compose UI
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui.tooling.preview)

    // Retrofit: make API requests
    implementation(libs.retrofit)

    // Gson: convert JSON responses into Kotlin objects
    implementation(libs.converter.gson)

    // Paging 3: load data in pages
    implementation(libs.androidx.paging.runtime)
    implementation(libs.hilt.android)

    // HTTP request and response logging
    implementation(libs.logging.interceptor)

    implementation("androidx.hilt:hilt-navigation-compose:1.3.0")

    ksp(libs.hilt.compiler)

    implementation("androidx.paging:paging-compose:3.5.2")
    implementation("io.coil-kt:coil-compose:2.7.0")

}