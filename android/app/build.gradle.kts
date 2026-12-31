plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
    alias(libs.plugins.google.services) apply false
}

// google-services.json n'est jamais commité (dépôt public). Sans lui, le plugin ferait
// échouer le build : on ne l'applique que si le fichier est présent.
val hasGoogleServices = file("google-services.json").exists()
if (hasGoogleServices) apply(plugin = libs.plugins.google.services.get().pluginId)

// Drapeaux de développement, ex. : ./gradlew installDebug -PuseFakeAuth=false
val useFakeAuth = providers.gradleProperty("useFakeAuth").map { it.toBoolean() }
    .getOrElse(!hasGoogleServices)
val useAuthEmulator = providers.gradleProperty("useAuthEmulator").map { it.toBoolean() }
    .getOrElse(false)

android {
    namespace = "fr.saveursparmentier.atelier"
    compileSdk = 36

    defaultConfig {
        applicationId = "fr.saveursparmentier.atelier"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "0.1.0"
    }

    buildTypes {
        debug {
            buildConfigField("boolean", "USE_FAKE_AUTH", "$useFakeAuth")
            buildConfigField("boolean", "USE_AUTH_EMULATOR", "$useAuthEmulator")
        }
        release {
            // Une version livrée ne doit jamais pouvoir utiliser la fausse authentification.
            buildConfigField("boolean", "USE_FAKE_AUTH", "false")
            buildConfigField("boolean", "USE_AUTH_EMULATOR", "false")
            isMinifyEnabled = false
        }
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    val composeBom = platform(libs.compose.bom)
    implementation(composeBom)
    implementation(libs.compose.ui)
    implementation(libs.compose.ui.tooling.preview)
    implementation(libs.compose.material3)
    debugImplementation(libs.compose.ui.tooling)

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)

    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    implementation(libs.hilt.navigation.compose)

    implementation(platform(libs.firebase.bom))
    implementation(libs.firebase.auth)
    implementation(libs.coroutines.android)
    implementation(libs.coroutines.play.services)

    testImplementation(libs.junit)
    testImplementation(libs.coroutines.test)
}
