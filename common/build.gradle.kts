plugins {
    java
    id("xyz.wagyourtail.unimined") version "2.1.0"
}


repositories {
    mavenCentral()
    maven("https://maven.fabricmc.net/")
    maven("https://maven.minecraftforge.net/")
}

unimined {
    minecraft {
        version.set(providers.gradleProperty("minecraft_version"))



    }
}

