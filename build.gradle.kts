plugins {
    java
    id("xyz.wagyourtail.unimined") version "2.1.1"
}


repositories {
    mavenCentral()

}

unimined {
    bta {
        version.set(providers.gradleProperty("minecraft_version"))

    }

    mod {
        id.set(providers.gradleProperty("modid"))
        name = "examplemod"
        version.set(providers.gradleProperty("version"))

    }
}

