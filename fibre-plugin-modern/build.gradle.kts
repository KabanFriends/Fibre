plugins {
    java
}

dependencies {
    compileOnly(project(":fibre-plugin"))
    compileOnly("org.jspecify:jspecify:1.0.0")
    compileOnly("io.papermc.paper:paper-api:26.4.1.build.90-beta")
}
