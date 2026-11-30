plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.gms.google.services)
}

android {
<<<<<<<< HEAD:AEA1/LazyColumn/app/build.gradle.kts
    namespace = "org.insbaixcamp.lazycolumn"
========
    namespace = "org.insbaixcamp.bmijetpackcomposer"
>>>>>>>> 7d88d9df195a90705ce7815927ee95e3a429fcc5:AEA1/AppFitness_Nou/AEA1/AppFitness_Nou/AEA1/BMI_Jetpack_Composer/app/build.gradle.kts
    compileSdk {
        version = release(37)
    }

    defaultConfig {
<<<<<<<< HEAD:AEA1/LazyColumn/app/build.gradle.kts
        applicationId = "org.insbaixcamp.lazycolumn"
========
        applicationId = "org.insbaixcamp.bmijetpackcomposer"
>>>>>>>> 7d88d9df195a90705ce7815927ee95e3a429fcc5:AEA1/AppFitness_Nou/AEA1/AppFitness_Nou/AEA1/BMI_Jetpack_Composer/app/build.gradle.kts
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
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
}

dependencies {
    implementation("com.google.firebase:firebase-firestore")
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation("androidx.compose.material:material-icons-extended")
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.firebase.firestore)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}