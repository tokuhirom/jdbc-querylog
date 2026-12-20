description = "JDBC query log"

dependencies {
    "api"(project(":jdbc-tracer"))
    "implementation"("org.slf4j:slf4j-api:1.7.36")
    // 0.3.x dropped the v2 API used by QueryLogDriver.
    "implementation"("de.vandermeer:asciitable:0.2.5")
}
