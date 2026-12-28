plugins {
    id("java")
}

group = "com.axway.library"
version = "1.0.3"

java {
    sourceCompatibility = JavaVersion.VERSION_11
}

configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
    }
}

tasks.withType<Jar> {
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    from(configurations.compileClasspath.map { config -> config.map { if (it.isDirectory) it else zipTree(it) } })
}
repositories {
    mavenCentral()
}

object DependencyVersions {
    const val JACKSON = "2.17.1"
    const val LOMBOK = "1.18.30"
    const val HTTPCLIENT5 = "5.3"
    const val SWAGGER_REQUEST_VALIDATOR_CORE = "2.46.0"
    const val APIGW_DEPENDENCY = "7.7.0.20230830"
    const val EHCACHE = "2.10.9.2"
    const val JAVAX_MAIL_API = "1.6.2"
}

dependencies {
    implementation(enforcedPlatform("com.fasterxml.jackson:jackson-bom:${DependencyVersions.JACKSON}"))
    implementation("net.sf.ehcache:ehcache:${DependencyVersions.EHCACHE}")
    implementation("com.fasterxml.jackson.core:jackson-core")
    implementation("com.fasterxml.jackson.core:jackson-databind")
    compileOnly("org.projectlombok:lombok:${DependencyVersions.LOMBOK}")
    annotationProcessor("org.projectlombok:lombok:${DependencyVersions.LOMBOK}")
    implementation("org.apache.httpcomponents.client5:httpclient5:${DependencyVersions.HTTPCLIENT5}")
    implementation("com.atlassian.oai:swagger-request-validator-core:${DependencyVersions.SWAGGER_REQUEST_VALIDATOR_CORE}") {
        exclude(group = "com.sun.mail", module = "mailapi")
    }
    implementation("javax.mail:javax.mail-api:${DependencyVersions.JAVAX_MAIL_API}")
    implementation(fileTree(mapOf("dir" to "apigw-dependencies/${DependencyVersions.APIGW_DEPENDENCY}", "include" to listOf("*.jar"))))
}