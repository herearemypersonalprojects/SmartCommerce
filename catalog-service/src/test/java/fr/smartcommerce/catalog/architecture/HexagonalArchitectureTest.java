package fr.smartcommerce.catalog.architecture;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;

import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

class HexagonalArchitectureTest {

    private final JavaClasses classes =
            new ClassFileImporter()
                    .withImportOption(
                            new ImportOption.DoNotIncludeTests()
                    )
                    .importPackages("fr.smartcommerce.catalog");

    @Test
    void domainShouldNotDependOnApplicationOrInfrastructure() {

        noClasses()
                .that()
                .resideInAPackage("..domain..")
                .should()
                .dependOnClassesThat()
                .resideInAnyPackage(
                        "..application..",
                        "..infrastructure.."
                )
                .check(classes);
    }

    @Test
    void applicationShouldNotDependOnInfrastructure() {

        noClasses()
                .that()
                .resideInAPackage("..application..")
                .should()
                .dependOnClassesThat()
                .resideInAPackage("..infrastructure..")
                .check(classes);
    }

    @Test
    void applicationCoreShouldNotDependOnFrameworks() {

        noClasses()
                .that()
                .resideInAnyPackage(
                        "..domain..",
                        "..application.."
                )
                .should()
                .dependOnClassesThat()
                .resideInAnyPackage(
                        "org.springframework..",
                        "jakarta.persistence..",
                        "jakarta.validation..",
                        "org.hibernate..",
                        "org.apache.kafka.."
                )
                .check(classes);
    }

    @Test
    void restAdaptersShouldNotDependOnConcreteRepositories() {

        noClasses()
                .that()
                .resideInAPackage("..adapter.in.rest..")
                .should()
                .dependOnClassesThat()
                .resideInAnyPackage(
                        "..adapter.out..",
                        "..application.service.."
                )
                .check(classes);
    }
}