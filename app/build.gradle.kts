plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.thanakan.myinventory"

    // แก้จาก 35 เป็น 36 เพื่อให้รองรับ Library เวอร์ชันล่าสุดที่คุณมี
    compileSdk = 36

    defaultConfig {
        applicationId = "com.thanakan.myinventory"
        minSdk = 26
        // แก้ targetSdk ให้เป็น 36 ตามคำแนะนำของ Android Studio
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
}

dependencies {
    // ใช้เวอร์ชันที่เสถียรสำหรับ Material และ CardView
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.cardview:cardview:1.0.0")

    // กลุ่ม Library ของ AndroidX ที่ดึงค่ามาจาก libs.versions.toml
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}