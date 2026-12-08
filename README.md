# fdx-box2d

Debug rendering and math conversions for jBox2D applications using libFDX. The adapter depends on [libFDX](https://github.com/libfdx/libfdx) and [jBox2D](https://github.com/xpenatan/jBox2D). The [version catalog](gradle/libs.versions.toml) records the compatible versions. Select the matching jBox2D runtime for each application platform.

## Use a snapshot

A successful [Snapshot workflow](https://github.com/libfdx/fdx-box2d/actions/workflows/snapshot.yml) publishes `io.github.libfdx:box2d_ext:<commit>-SNAPSHOT` on Sonatype. Replace `<commit>` with the first seven characters of the fdx-box2d commit from that run.

```kotlin
repositories {
    mavenCentral()
    maven("https://central.sonatype.com/repository/maven-snapshots/")
}

dependencies {
    implementation("com.github.xpenatan.jBox2D:core:<binding-version>")
    implementation("io.github.libfdx:box2d_ext:<commit>-SNAPSHOT")
}
```
