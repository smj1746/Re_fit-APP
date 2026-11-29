plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
<<<<<<< HEAD
=======
    id("kotlin-kapt")  // KSP 대신 kapt 사용
>>>>>>> origin/mywork
}

android {
    namespace = "com.example.myapplication"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.myapplication"
        minSdk = 29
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
<<<<<<< HEAD
=======
        mlModelBinding = true
>>>>>>> origin/mywork
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

<<<<<<< HEAD
    implementation("com.google.mlkit:object-detection:17.0.0")   // ML Kit 객체 감지
    implementation("androidx.activity:activity-compose:1.9.0")   // Compose에서 Activity Result 사용
    implementation("androidx.webkit:webkit:1.8.0")              // WebView 지원

=======
    // CameraX 의존성
    implementation("androidx.camera:camera-core:1.3.1")
    implementation("androidx.camera:camera-camera2:1.3.1")
    implementation("androidx.camera:camera-lifecycle:1.3.1")
    implementation("androidx.camera:camera-view:1.3.1")

    // ML Kit 의존성
    implementation("com.google.mlkit:pose-detection:18.0.0-beta3")  // ML Kit 포즈 감지
    implementation("com.google.mlkit:pose-detection-accurate:18.0.0-beta3")  // 정확한 포즈 감지
    implementation("com.google.mlkit:object-detection:17.0.0")   // ML Kit 객체 감지

    // TensorFlow Lite 의존성
    implementation("org.tensorflow:tensorflow-lite:2.13.0")
    implementation("org.tensorflow:tensorflow-lite-support:0.4.4")
    implementation("org.tensorflow:tensorflow-lite-metadata:0.4.4")

    // 기타 의존성
    implementation("androidx.activity:activity-compose:1.9.0")   // Compose에서 Activity Result 사용
    implementation("androidx.webkit:webkit:1.8.0")              // WebView 지원

    // Accompanist (권한 처리)
    implementation("com.google.accompanist:accompanist-permissions:0.34.0")

    // Navigation Compose
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // DataStore (설정 저장)
    implementation("androidx.datastore:datastore-preferences:1.0.0")

    // Material Icons Extended
    implementation("androidx.compose.material:material-icons-extended:1.6.3")

    // Room Database
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")  // ksp 대신 kapt 사용

    // API 호출 의존성
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)
    implementation(libs.gson)
>>>>>>> origin/mywork

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
    
}
