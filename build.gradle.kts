plugins {
    java
    id("xyz.wagyourtail.unimined") version "2.1.0"
}


repositories {
    mavenCentral()

}

unimined {
    nsss {
        version.set(providers.gradleProperty("minecraft_version"))
        side = xyz.wagyourtail.unimined.api.spec.Side.CLIENT
        file("dist.jar")

    }

    mod {
        id.set(providers.gradleProperty("modid"))
        name = "examplemod"
        version.set(providers.gradleProperty("version"))

    }
}

