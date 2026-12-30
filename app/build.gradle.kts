plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.lextezy.tambiolo"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.lextezy.tambiolo"
        minSdk = 26
        targetSdk = 36
        versionCode = 8
        versionName = "1.6"
    }

    buildTypes {
        debug {
            // Google's TEST ads while developing, so you never tap your own real ads.
            manifestPlaceholders["admobAppId"] = "ca-app-pub-3940256099942544~3347511713"
            buildConfigField("String", "BANNER_AD_UNIT_ID", "\"ca-app-pub-3940256099942544/6300978111\"")
        }
        release {
            // Real AdMob ids (Lotto Tambiolo / main_banner).
            manifestPlaceholders["admobAppId"] = "ca-app-pub-5472584798135405~6915364225"
            buildConfigField("String", "BANNER_AD_UNIT_ID", "\"ca-app-pub-5472584798135405/7540296161\"")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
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
        buildConfig = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    // Ads pulls in an old fragment library that Play flags; this forces a current one.
    implementation(libs.androidx.fragment.ktx)
    implementation(libs.play.review)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.core)
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.play.services.ads)
    implementation(libs.billing.ktx)
    implementation(libs.ump)
    implementation(libs.androidx.work.runtime.ktx)
    testImplementation(libs.junit)
    debugImplementation(libs.androidx.compose.ui.tooling)
}
