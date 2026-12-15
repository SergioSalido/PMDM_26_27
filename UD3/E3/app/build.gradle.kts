plugins { id("com.android.application") }
android {
    namespace = "com.salido.ud3.e3"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.salido.ud3.e3"
        minSdk = 33
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
}
dependencies {
    implementation("androidx.media3:media3-exoplayer:1.8.0")
    implementation("androidx.media3:media3-ui:1.8.0")
}
