description = "JDBC tracer"

dependencies {
    // Mockito 4.x is the last line that runs on Java 8.
    "testImplementation"("org.mockito:mockito-core:4.11.0")
    // Newer Byte Buddy so the mocks also work on recent JDKs (25).
    "testImplementation"("net.bytebuddy:byte-buddy:1.18.17")
    "testImplementation"("net.bytebuddy:byte-buddy-agent:1.18.17")
    // H2 2.2.x is the last line that runs on Java 8.
    "testImplementation"("com.h2database:h2:2.2.224")
    "testImplementation"("junit:junit:4.13.2")
    // AssertJ 3.x still supports Java 8.
    "testImplementation"("org.assertj:assertj-core:3.27.7")
}
