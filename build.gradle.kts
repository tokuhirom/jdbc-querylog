import com.vanniktech.maven.publish.MavenPublishBaseExtension

plugins {
    id("com.vanniktech.maven.publish") version "0.37.0" apply false
}

subprojects {
    apply(plugin = "java")

    group = "me.geso.jdbcquerylog"
    // Release builds get the version from the GitHub release tag (see .github/workflows/release.yml).
    version = System.getenv("LIB_VERSION") ?: "0.0.0-SNAPSHOT"

    repositories {
        mavenCentral()
    }

    dependencies {
        // Lombok is only needed at compile time (it used to leak into the POM as a runtime dependency).
        "compileOnly"("org.projectlombok:lombok:1.18.48")
        "annotationProcessor"("org.projectlombok:lombok:1.18.48")
    }

    // The libraries still target Java 8 bytecode so existing users are not cut off.
    // Gradle itself needs JDK 17+ to run; javac's --release flag produces Java 8 class files.
    tasks.withType<JavaCompile>().configureEach {
        options.release = 8
        options.encoding = "UTF-8"
        // Silence "source value 8 is obsolete" from newer JDKs.
        options.compilerArgs.addAll(listOf("-Xlint:all", "-Xlint:-options", "-Xlint:-processing"))
    }

    tasks.withType<Javadoc>().configureEach {
        options.encoding = "UTF-8"
    }

    // CI runs the tests on each LTS JDK. Pass -PtestJavaVersion=8 (etc.) to run them on that JDK
    // through a Gradle toolchain instead of the JDK running Gradle.
    val testJavaVersion = providers.gradleProperty("testJavaVersion")
    val javaToolchains = the<JavaToolchainService>()
    tasks.withType<Test>().configureEach {
        if (testJavaVersion.isPresent) {
            javaLauncher = javaToolchains.launcherFor {
                languageVersion = JavaLanguageVersion.of(testJavaVersion.get())
            }
        }
    }
}

// The two library modules are published to Maven Central with the same coordinates as before.
configure(listOf(project(":jdbc-tracer"), project(":jdbc-querylog"))) {
    apply(plugin = "java-library")
    apply(plugin = "com.vanniktech.maven.publish")

    configure<MavenPublishBaseExtension> {
        publishToMavenCentral(automaticRelease = true)
        signAllPublications()

        coordinates("me.geso.jdbcquerylog", project.name, version.toString())

        pom {
            name = "me.geso.jdbcquerylog:${project.name}"
            description = project.description
            url = "https://github.com/tokuhirom/jdbc-querylog"
            licenses {
                license {
                    name = "MIT License"
                    url = "https://opensource.org/licenses/MIT"
                }
            }
            developers {
                developer {
                    id = "tokuhirom"
                    name = "Tokuhiro Matsuno"
                    email = "tokuhirom@gmail.com"
                }
            }
            scm {
                url = "https://github.com/tokuhirom/jdbc-querylog"
                connection = "scm:git:https://github.com/tokuhirom/jdbc-querylog.git"
                developerConnection = "scm:git:ssh://git@github.com/tokuhirom/jdbc-querylog.git"
            }
        }
    }
}
