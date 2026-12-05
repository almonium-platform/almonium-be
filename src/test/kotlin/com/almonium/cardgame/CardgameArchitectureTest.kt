package com.almonium.cardgame

import com.tngtech.archunit.core.importer.ClassFileImporter
import com.tngtech.archunit.core.importer.ImportOption
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses
import org.junit.jupiter.api.Test

/**
 * The handoff asks for four modules of which only the server knows about Spring. They are four
 * packages of one Maven module here, so these rules hold the boundaries a module would have held.
 */
internal class CardgameArchitectureTest {
    private val classes = ClassFileImporter().withImportOption(ImportOption.DoNotIncludeTests()).importPackages("com.almonium.cardgame")

    @Test
    fun `the engine depends on nothing but Kotlin, the JDK, a JSON parser and the schema validator`() {
        classes()
            .that()
            .resideInAPackage("com.almonium.cardgame.engine..")
            .should()
            .onlyDependOnClassesThat()
            .resideInAnyPackage(
                "com.almonium.cardgame.engine..",
                "kotlin..",
                "java..",
                "org.jetbrains.annotations..",
                "com.fasterxml.jackson..",
                "com.networknt.schema..",
            ).check(classes)
    }

    @Test
    fun `the bots depend on the engine only`() {
        classes()
            .that()
            .resideInAPackage("com.almonium.cardgame.bots..")
            .should()
            .onlyDependOnClassesThat()
            .resideInAnyPackage(
                "com.almonium.cardgame.bots..",
                "com.almonium.cardgame.engine..",
                "kotlin..",
                "java..",
                "org.jetbrains.annotations..",
            ).check(classes)
    }

    @Test
    fun `the simulator depends on the engine and the bots only`() {
        classes()
            .that()
            .resideInAPackage("com.almonium.cardgame.sim..")
            .should()
            .onlyDependOnClassesThat()
            .resideInAnyPackage(
                "com.almonium.cardgame.sim..",
                "com.almonium.cardgame.bots..",
                "com.almonium.cardgame.engine..",
                "kotlin..",
                "java..",
                "org.jetbrains.annotations..",
            ).check(classes)
    }

    @Test
    fun `only the server knows about Spring and the rest of the application`() {
        noClasses()
            .that()
            .resideInAnyPackage("com.almonium.cardgame.engine..", "com.almonium.cardgame.bots..", "com.almonium.cardgame.sim..")
            .should()
            .dependOnClassesThat()
            .resideInAnyPackage("org.springframework..", "jakarta..", "com.almonium.cardgame.server..")
            .check(classes)
    }
}
