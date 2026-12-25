plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.neonnotes"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.neonnotes"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
        vectorDrawables { useSupportLibrary = true }
    }

    buildTypes {
        release {
            // MVP: подписываем debug-ключом, чтобы APK ставился на устройство.
            // Для публикации в Google Play заменить на собственный keystore.
            signingConfig = signingConfigs.getByName("debug")
            isMinifyEnabled = false
            // lintVital требует lint-gradle, которого нет в оффлайн-кэше сборки
            lint {
                checkReleaseBuilds = false
                abortOnError = false
            }
        }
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

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

// РћС„С„Р»Р°Р№РЅ-СЃР±РѕСЂРєР°: РІС‹СЂР°РІРЅРёРІР°РµРј С‚СЂР°РЅР·РёС‚РёРІРЅС‹Рµ РІРµСЂСЃРёРё kotlin-stdlib-* РЅР° С‚Рµ, С‡С‚Рѕ РµСЃС‚СЊ РІ РєСЌС€Рµ.
configurations.all {
    resolutionStrategy.force(
        "org.jetbrains.kotlin:kotlin-stdlib:2.0.21",
        "org.jetbrains.kotlin:kotlin-stdlib-jdk7:1.9.20",
        "org.jetbrains.kotlin:kotlin-stdlib-jdk8:1.9.20",
        "org.jetbrains.kotlin:kotlin-stdlib-common:2.0.21"
    )
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.10.01")
    implementation(composeBom)

    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.6")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.6")
    // РЇРІРЅС‹Рµ РІРµСЂСЃРёРё, С‡С‚РѕР±С‹ Gradle РЅРµ С‚СЏРЅСѓР» С‚СЂР°РЅР·РёС‚РёРІРЅРѕ 2.6.2 (РєРѕС‚РѕСЂРѕР№ РЅРµС‚ РІ РєСЌС€Рµ РѕС„С„Р»Р°Р№РЅ)
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-common-java8:2.8.7")
    implementation("androidx.lifecycle:lifecycle-process:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-savedstate:2.8.7")
    implementation("androidx.compose.ui:ui:1.7.6")
    implementation("androidx.compose.ui:ui-graphics:1.7.6")
    implementation("androidx.compose.material3:material3:1.3.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    testImplementation("junit:junit:4.13.2")
    testImplementation("org.json:json:20240303")
}


