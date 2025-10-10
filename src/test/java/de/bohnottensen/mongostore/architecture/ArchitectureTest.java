package de.bohnottensen.mongostore.architecture;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.fields;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Architecture rules to support SOLID principles and clean layering.
 * These tests are intentionally minimal and non-invasive: if layers/packages don't exist yet,
 * the rules will still pass. As the project grows, these rules will help keep the structure in shape.
 */
@AnalyzeClasses(packages = "de.bohnottensen.mongostore", importOptions = ImportOption.DoNotIncludeTests.class)
public class ArchitectureTest {

    private static final JavaClasses CLASSES =
            new ClassFileImporter().withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
                    .importPackages("de.bohnottensen.mongostore");

    // Dependency Inversion & Clean DI: avoid field injection
    @ArchTest
    static final ArchRule no_field_injection =
            fields()
                    .should()
                    .notBeAnnotatedWith(Autowired.class)
                    .because("Use constructor injection to respect DIP and enable testability");

    // Services should not access controllers (keep web layer separate)
    @ArchTest
    static final ArchRule services_should_not_access_controllers =
            classes()
                    .that()
                    .resideInAPackage("..service..")
                    .should()
                    .onlyAccessClassesThat()
                    .resideInAnyPackage("..service..", "..repository..", "..Model..", "java..", "jakarta..", "org.springframework..", "com.tngtech.archunit..")
                    .because("Service layer should not depend on web layer (SRP/DIP)")
                    .allowEmptyShould(true);

    // Repositories should not access service or controller (repositories are the lowest layer)
    @ArchTest
    static final ArchRule repositories_should_not_access_service_or_controller =
            classes()
                    .that()
                    .resideInAPackage("..repository..")
                    .should()
                    .onlyAccessClassesThat()
                    .resideInAnyPackage("..repository..", "java..", "jakarta..", "org.springframework..", "com.tngtech.archunit..")
                    .because("Repository layer should not depend on higher layers (SRP/DIP)")
                    .allowEmptyShould(true);

    // Controllers should not directly depend on repositories (extra safety)
    @ArchTest
    static final ArchRule controllers_should_not_access_repositories =
            classes()
                    .that()
                    .resideInAPackage("..controller..")
                    .should()
                    .onlyAccessClassesThat()
                    .resideInAnyPackage("..controller..", "..service..", "..Model..", "java..", "jakarta..", "org.springframework..", "com.tngtech.archunit..")
                    .because("Controllers should delegate to services and not access repositories directly (SRP/DIP)")
                    .allowEmptyShould(true);
}
