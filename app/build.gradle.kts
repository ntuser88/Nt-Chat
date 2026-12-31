plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.gms.google-services")
}
val telegramApiId = providers.environmentVariable("TELEGRAM_API_ID").orElse("0").get()
val telegramApiHash = providers.environmentVariable("TELEGRAM_API_HASH").orElse("").get()
val keystorePassword = providers.environmentVariable("NTCHAT_KEYSTORE_PASSWORD").orElse("").get()

android {
    namespace = "com.ntuser.ntchat"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.ntuser.ntchat"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
    signingConfigs {
        create("ntchat") {
            storeFile = file("NT-CHAT-release.jks")
            storePassword = keystorePassword
            keyAlias = "ntchat"
            this.keyPassword = keystorePassword
        }
    }
    buildTypes {
        debug {
            signingConfig = signingConfigs.getByName("ntchat")
        }
        release {
            signingConfig = signingConfigs.getByName("ntchat")
            isMinifyEnabled = false
        }
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    defaultConfig {
        buildConfigField("int", "TELEGRAM_API_ID", telegramApiId)
        buildConfigField("String", "TELEGRAM_API_HASH", "\"$telegramApiHash\"")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.activity:activity-compose:1.10.0")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.media3:media3-exoplayer:1.5.1")
    implementation("androidx.media3:media3-ui:1.5.1")
    implementation("androidx.media3:media3-transformer:1.5.1")
    implementation("com.airbnb.android:lottie-compose:6.6.7")
    implementation("androidx.annotation:annotation:1.9.1")
    implementation("com.google.android.gms:play-services-code-scanner:16.1.0")
    implementation("com.google.zxing:core:3.5.3")
    implementation("io.github.pytgcalls:ntgcalls:3.0.0")
    implementation(platform("com.google.firebase:firebase-bom:35.3.0"))
    implementation("com.google.firebase:firebase-messaging")
    debugImplementation("androidx.compose.ui:ui-tooling")
}
