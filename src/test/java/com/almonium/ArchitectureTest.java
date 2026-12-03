package com.almonium;

import static com.tngtech.archunit.base.DescribedPredicate.describe;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static org.assertj.core.api.Assertions.assertThat;

import com.almonium.auth.common.annotation.Auth;
import com.almonium.infra.stats.repository.LanguagePulseStore;
import com.almonium.learning.lexicon.door.Dictionary;
import com.almonium.learning.lexicon.repository.EntryReportStore;
import com.almonium.learning.lexicon.repository.SenseComparisonStore;
import com.almonium.learning.lexicon.service.LexiconLookupService;
import com.almonium.learning.lexicon.service.SenseVersions;
import com.almonium.learning.play.repository.HigherLowerWordStore;
import com.almonium.learning.play.repository.SpellTheSoundStore;
import com.almonium.user.core.model.entity.User;
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import jakarta.persistence.Entity;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@AnalyzeClasses(packages = "com.almonium", importOptions = ImportOption.DoNotIncludeTests.class)
class ArchitectureTest {

    @ArchTest
    static final ArchRule controllers_must_not_access_repositories = noClasses()
            .that()
            .resideInAPackage("..controller..")
            .should()
            .dependOnClassesThat()
            .resideInAPackage("..repository..")
            .because("controllers should delegate persistence work to application services");

    @ArchTest
    static final ArchRule services_must_not_depend_on_controllers = noClasses()
            .that()
            .resideInAPackage("..service..")
            .should()
            .dependOnClassesThat()
            .resideInAPackage("..controller..")
            .because("application services must remain independent of the web layer");

    @ArchTest
    static final ArchRule repositories_must_not_depend_on_controllers = noClasses()
            .that()
            .resideInAPackage("..repository..")
            .should()
            .dependOnClassesThat()
            .resideInAPackage("..controller..")
            .because("persistence must remain independent of the web layer");

    private static final List<Class<?>> DICTIONARY_READERS = List.of(
            LexiconLookupService.class, HigherLowerWordStore.class, SpellTheSoundStore.class, SenseVersions.class);

    @ArchTest
    static final ArchRule the_dictionary_is_asked_only_through_its_door = noClasses()
            .that()
            .resideOutsideOfPackage("..lexicon.door..")
            .should()
            .dependOnClassesThat(describe(
                    "read only the dictionary's tables",
                    target -> DICTIONARY_READERS.stream().anyMatch(target::isEquivalentTo)))
            .orShould()
            .callMethod(EntryReportStore.class, "senseTarget", String.class, UUID.class)
            .orShould()
            .callMethod(EntryReportStore.class, "wordTarget", String.class, String.class)
            .orShould()
            .callMethod(EntryReportStore.class, "standing", Dictionary.Reported.class)
            .orShould()
            .callMethod(SenseComparisonStore.class, "facts", UUID.class)
            .orShould()
            .callMethod(LanguagePulseStore.class, "lemmas")
            .because("the dictionary may be another backend's: what reads its tables is reached through Dictionary, "
                    + "which answers from here or asks there");

    @ArchTest
    static void controllers_must_not_bind_persistence_entities(JavaClasses classes) {
        List<String> violations = new ArrayList<>();

        classes.stream()
                .filter(javaClass -> javaClass.getPackageName().contains(".controller."))
                .flatMap(javaClass -> javaClass.getMethods().stream())
                .forEach(method -> method.getParameters().forEach(parameter -> {
                    if (parameter.getRawType().isEquivalentTo(User.class)) {
                        if (!parameter.isAnnotatedWith(Auth.class)) {
                            violations.add(method.getFullName() + " accepts User without @Auth");
                        }
                    } else if (parameter.getRawType().isAnnotatedWith(Entity.class)) {
                        violations.add(method.getFullName() + " binds JPA entity "
                                + parameter.getRawType().getName());
                    }
                }));

        assertThat(violations)
                .as("controllers may receive User only through the trusted @Auth resolver and must not bind entities")
                .isEmpty();
    }
}
