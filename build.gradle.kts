plugins {
    java
    id("xyz.wagyourtail.unimined") version "2.1.0"
}


repositories {
    mavenCentral()

}

unimined {
    bta {
        version.set(providers.gradleProperty("minecraft_version"))
        side = xyz.wagyourtail.unimined.api.spec.Side.MERGED
        loader("bta-babric", providers.gradleProperty("bta_babric_version").get())
    }

    mod {
        id.set(providers.gradleProperty("modid"))
        name = "examplemod"
        version.set(providers.gradleProperty("version"))
        loader("bta-babric") {}

    }
}

