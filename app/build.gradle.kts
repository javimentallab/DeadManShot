import com.android.build.api.variant.BuildConfigField
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.javimetallab.deadmanshot"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.javimetallab.deadmanshot"
        // Android 12: exact alarms with their own permission and expedited jobs
        // without a foreground service.
        minSdk = 31
        targetSdk = 36
        versionCode = 12
        versionName = "0.9.9"
    }

    // The release key lives outside the repo; keystore.properties (gitignored)
    // points at it. Without that file, release builds come out unsigned.
    val keystoreProps = rootProject.file("keystore.properties")
        .takeIf { it.exists() }
        ?.let { file -> Properties().apply { file.inputStream().use(::load) } }

    signingConfigs {
        if (keystoreProps != null) {
            create("release") {
                storeFile = file(keystoreProps.getProperty("storeFile"))
                storePassword = keystoreProps.getProperty("storePassword")
                keyAlias = keystoreProps.getProperty("keyAlias")
                keyPassword = keystoreProps.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.findByName("release")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    // "libre" is the app of GitHub and F-Droid: no ads, no purchases and none of their
    // libraries. The others are the free app of each store, with an ad when it is opened
    // and a purchase that removes it.
    flavorDimensions += "store"
    productFlavors {
        create("libre") {
            dimension = "store"
            isDefault = true
        }
        create("play") { dimension = "store" }
        create("onestore") { dimension = "store" }
        create("huawei") {
            dimension = "store"
            proguardFile("src/huawei/rules.pro")
        }
    }
    sourceSets {
        getByName("play") {
            java.srcDirs("src/shop/java", "src/admob/java")
            manifest.srcFile("src/admob/AndroidManifest.xml")
        }
        getByName("onestore") {
            java.srcDirs("src/shop/java", "src/admob/java")
        }
        getByName("huawei") {
            java.srcDirs("src/shop/java")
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
    // No encrypted dependency blob in the APK: F-Droid rejects it.
    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }
    packaging {
        resources.excludes += "/META-INF/{AL2.0,LGPL2.1}"
    }
}

// The ids of the ads live outside the repo, like the key. Debug builds always use the test
// ids of Google and Huawei: opening real ads by hand gets an account closed.
val adIds = rootProject.file("ads.properties")
    .takeIf { it.exists() }
    ?.let { file -> Properties().apply { file.inputStream().use(::load) } }
val testAdIds = Properties().apply {
    setProperty("admobAppId", "ca-app-pub-3940256099942544~3347511713")
    setProperty("admobAdUnit", "ca-app-pub-3940256099942544/9257395921")
    setProperty("onestoreAdUnit", "ca-app-pub-3940256099942544/9257395921")
    setProperty("huaweiAppId", "0")
    setProperty("huaweiAdUnit", "teste9ih9j0rc3")
    setProperty("huaweiIapKey", "")
}
fun idsOf(flavor: String?) = when (flavor) {
    "libre" -> emptyList()
    "huawei" -> listOf("huaweiAppId", "huaweiAdUnit", "huaweiIapKey")
    // Same AdMob app as Google Play, but its own ad unit, so the earnings of each store can be told apart.
    "onestore" -> listOf("admobAppId", "onestoreAdUnit")
    else -> listOf("admobAppId", "admobAdUnit")
}

// Without its ids a store has no release, so one with test ads cannot be published. And
// without Huawei's repository (see settings.gradle.kts) there is nothing to build for it.
androidComponents.beforeVariants { variant ->
    val release = variant.buildType == "release"
    val complete = idsOf(variant.flavorName).all { !adIds?.getProperty(it).isNullOrBlank() }
    val reachable = variant.flavorName != "huawei" || adIds?.getProperty("huaweiRepo") != null
    if ((release && !complete) || !reachable) variant.enable = false
}

androidComponents.onVariants { variant ->
    val ids = (if (variant.buildType == "release") adIds else testAdIds) ?: Properties()
    val names = idsOf(variant.flavorName)
    val unit = names.firstOrNull { it.endsWith("AdUnit") }?.let(ids::getProperty).orEmpty()
    variant.buildConfigFields.put("AD_UNIT", BuildConfigField("String", "\"$unit\"", null))
    names.forEach { variant.manifestPlaceholders.put(it, ids.getProperty(it)) }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.activity.compose)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.material.icons.extended)
    debugImplementation(libs.androidx.ui.tooling)

    implementation(libs.androidx.work.runtime.ktx)
    implementation(libs.jsch)

    // AdMob asks for Guava 31.1, with known vulnerabilities; this version wins over it.
    constraints {
        "playImplementation"(libs.guava)
        "onestoreImplementation"(libs.guava)
    }
    "playImplementation"(libs.admob)
    "playImplementation"(libs.ump)
    "playImplementation"(libs.play.billing)
    "onestoreImplementation"(libs.admob)
    "onestoreImplementation"(libs.ump)
    "onestoreImplementation"(libs.onestore.iap)
    "huaweiImplementation"(libs.petal.ads)
    "huaweiImplementation"(libs.petal.consent)
    "huaweiImplementation"(libs.huawei.iap)

    testImplementation(libs.junit)
}
