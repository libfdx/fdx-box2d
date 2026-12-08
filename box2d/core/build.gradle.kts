plugins {
    `java-library`
    `maven-publish`
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    withSourcesJar()
    withJavadocJar()
}

base { archivesName.set("box2d_ext") }

dependencies {
    compileOnlyApi(libs.jbox2d.core)
    api(libs.libfdx.graphics)
    api(libs.libfdx.camera)
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = "box2d_ext"
            from(components["java"])
        }
    }
}
