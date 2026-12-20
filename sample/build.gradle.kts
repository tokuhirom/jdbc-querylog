plugins {
    application
}

application {
    mainClass = "com.example.Main"
}

dependencies {
    implementation(project(":jdbc-querylog"))
    implementation("de.vandermeer:asciitable:0.2.5")
    runtimeOnly("org.slf4j:slf4j-simple:1.7.36")
    runtimeOnly("com.h2database:h2:2.2.224")
}
