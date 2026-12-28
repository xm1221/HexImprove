package heximprove

import libs
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.api.tasks.javadoc.Javadoc
import org.gradle.external.javadoc.StandardJavadocDocletOptions
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    java
    kotlin("jvm")
    id("architectury-plugin")
}

val mavenGroup: String by project
val modVersion: String by project
val hexcastingCiBuild: String by project
val paucalCiBuild: String by project
val javaVersion = libs.versions.java.get().toInt()
val minecraftVersion = libs.versions.minecraft.get()
val release = System.getenv("RELEASE") == "true"

group = mavenGroup
version = if (release) "$modVersion+$minecraftVersion" else "$modVersion+$minecraftVersion-SNAPSHOT"

repositories {
    // Direct BlameJared Jenkins CI Ivy repositories for unreleased 1.21.1 Hex Casting & PAUCAL builds.
    ivy {
        name = "BlameJaredCI-Hexcasting-Fabric"
        url = uri("https://ci.blamejared.com/job/petrakat/job/Hexcasting/job/1.21/$hexcastingCiBuild/artifact/Fabric/build/libs")
        patternLayout { artifact("[module]-[revision](-[classifier]).[ext]") }
        metadataSources { artifact() }
        content { includeModule("at.petra-k.ci", "hexcasting-fabric") }
    }
    ivy {
        name = "BlameJaredCI-Hexcasting-NeoForge"
        url = uri("https://ci.blamejared.com/job/petrakat/job/Hexcasting/job/1.21/$hexcastingCiBuild/artifact/Neoforge/build/libs")
        patternLayout { artifact("[module]-[revision](-[classifier]).[ext]") }
        metadataSources { artifact() }
        content { includeModule("at.petra-k.ci", "hexcasting-neoforge") }
    }
    ivy {
        name = "BlameJaredCI-PAUCAL-Common"
        url = uri("https://ci.blamejared.com/job/petrakat/job/PAUCAL/job/1.21/$paucalCiBuild/artifact/Common/build/libs")
        patternLayout { artifact("[module]-[revision](-[classifier]).[ext]") }
        metadataSources { artifact() }
        content { includeVersionByRegex("at.petra-k.ci", "paucal", ".*-common$") }
    }
    ivy {
        name = "BlameJaredCI-PAUCAL-Fabric"
        url = uri("https://ci.blamejared.com/job/petrakat/job/PAUCAL/job/1.21/$paucalCiBuild/artifact/Fabric/build/libs")
        patternLayout { artifact("[module]-[revision](-[classifier]).[ext]") }
        metadataSources { artifact() }
        content { includeVersionByRegex("at.petra-k.ci", "paucal", ".*-fabric$") }
    }
    ivy {
        name = "BlameJaredCI-PAUCAL-NeoForge"
        url = uri("https://ci.blamejared.com/job/petrakat/job/PAUCAL/job/1.21/$paucalCiBuild/artifact/Neoforge/build/libs")
        patternLayout { artifact("[module]-[revision](-[classifier]).[ext]") }
        metadataSources { artifact() }
        content { includeVersionByRegex("at.petra-k.ci", "paucal", ".*-neoforge$") }
    }

    mavenCentral()
    maven { url = uri("https://jitpack.io") }
    maven { url = uri("https://maven.blamejared.com") }
    maven { url = uri("https://maven.fabricmc.net/") }
    maven { url = uri("https://maven.hexxy.media") }
    maven { url = uri("https://maven.ladysnake.org/releases") }
    maven { url = uri("https://maven.minecraftforge.net/") }
    maven { url = uri("https://maven.neoforged.net/releases") }
    maven { url = uri("https://maven.parchmentmc.org") }
    maven { url = uri("https://maven.shedaniel.me") }
    maven { url = uri("https://maven.terraformersmc.com/releases") }
    maven { url = uri("https://maven.theillusivec4.top") }
    maven { url = uri("https://thedarkcolour.github.io/KotlinForForge") }
    exclusiveContent {
        filter {
            includeGroup("maven.modrinth")
        }
        forRepository {
            maven { url = uri("https://api.modrinth.com/maven") }
        }
    }
    exclusiveContent {
        filter {
            includeGroup("libs")
        }
        forRepository {
            flatDir { dir(rootProject.file("libs")) }
        }
    }
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(javaVersion)
    withSourcesJar()
}

kotlin {
    jvmToolchain(javaVersion)
    compilerOptions {
        jvmTarget = JvmTarget.fromTarget(javaVersion.toString())
    }
}

tasks {
    withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release = javaVersion
    }

    withType<Javadoc>().configureEach {
        options.encoding = "UTF-8"
        (options as StandardJavadocDocletOptions).apply {
            charSet = "UTF-8"
            docEncoding = "UTF-8"
        }
    }
}
