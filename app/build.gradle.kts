plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}
val telegramApiId = providers.environmentVariable("TELEGRAM_API_ID").orElse("0").get()
val telegramApiHash = providers.environmentVariable("TELEGRAM_API_HASH").orElse("").get()
val keystorePassword = providers.environmentVariable("NTCHAT_KEYSTORE_PASSWORD").orElse("").get()
val keyAlias = providers.environmentVariable("NTCHAT_KEY_ALIAS").orElse("").get()
val keyPassword = providers.environmentVariable("NTCHAT_KEY_PASSWORD").orElse("").get().ifBlank { keystorePassword }

android {
    namespace = "com.ntuser.ntchat"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.ntuser.ntchat"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
    signingConfigs {
        create("ntchat") {
            storeFile = file("NT-CHAT-release.jks")
            storePassword = keystorePassword
            this.keyAlias = keyAlias
            this.keyPassword = keyPassword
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
    implementation("androidx.annotation:annotation:1.9.1")
    debugImplementation("androidx.compose.ui:ui-tooling")
}
