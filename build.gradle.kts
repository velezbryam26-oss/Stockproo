// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false

    dependencies {

        implementation("androidx.navigation:navigation-compose:2.8.0")

        implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.3")

        implementation("androidx.activity:activity-compose:1.9.1")

        implementation("androidx.compose.ui:ui")
        implementation("androidx.compose.material3:material3")



    }


}

fun implementation(string: String) {
    TODO("Not yet implemented")
}
