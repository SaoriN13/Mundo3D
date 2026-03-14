plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.mundo3d"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.mundo3d"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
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

    implementation("org.jmonkeyengine:jme3-core:3.6.1-stable")
    implementation("org.jmonkeyengine:jme3-android:3.6.1-stable")
    implementation("org.jmonkeyengine:jme3-android-native:3.6.1-stable")
    implementation("org.jmonkeyengine:jme3-terrain:3.6.1-stable")

}