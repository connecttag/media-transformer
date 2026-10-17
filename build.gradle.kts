plugins {
    alias(libs.plugins.android.library)
    `maven-publish`
}

group = "org.connecttag.libs.kotlin"
version = "1.0.0"

android {
    namespace = "org.connecttag.services.media"
    compileSdk = 36

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

dependencies {
    implementation(libs.androidx.ktx)
    implementation(libs.androidx.exifinterface)
    implementation(libs.androidx.vectordrawable)
    implementation(libs.kotlinx.coroutines.android)
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "org.connecttag.libs.kotlin"
                artifactId = "media-transformer"
                version = "1.0.0"

                pom {
                    name.set("ConnectTag Media Transformer")
                    description.set("Android image compression, bitmap resizing, EXIF orientation correction, and URI-to-path resolution utilities")
                    url.set("https://github.com/connecttag/media-transformer")
                    licenses {
                        license {
                            name.set("The Apache License, Version 2.0")
                            url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
                        }
                    }
                    developers {
                        developer {
                            id.set("connecttagye")
                            name.set("Connect Tag")
                            email.set("connecttagye@gmail.com")
                        }
                    }
                    scm {
                        connection.set("scm:git:https://github.com/connecttag/media-transformer.git")
                        developerConnection.set("scm:git:ssh://git@github.com:connecttag/media-transformer.git")
                        url.set("https://github.com/connecttag/media-transformer/tree/main")
                    }
                }
            }
        }
    }
}
