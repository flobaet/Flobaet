package be.flobaet.pricing;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchRule;

import be.flobaet.pricing.archfixture.SpringDependentFixture;

class PricingArchitectureTests {

    private static final ArchRule NO_SPRING_IN_PRICING = noClasses()
            .that().resideInAPackage("be.flobaet.pricing..")
            .should().dependOnClassesThat().resideInAPackage("org.springframework..");

    @Test
    void pricingProductionClassesDoNotDependOnSpring() {
        JavaClasses productionClasses = new ClassFileImporter()
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
                .importPackages("be.flobaet.pricing");

        // Le package ne contient encore que des package-info : la règle ne doit pas échouer parce qu'elle est vide.
        NO_SPRING_IN_PRICING.allowEmptyShould(true).check(productionClasses);
    }

    @Test
    void ruleFailsWhenPricingClassDependsOnSpring() {
        JavaClasses fixtureClasses = new ClassFileImporter().importClasses(SpringDependentFixture.class);

        assertThatThrownBy(() -> NO_SPRING_IN_PRICING.check(fixtureClasses))
                .isInstanceOf(AssertionError.class)
                .hasMessageContaining("org.springframework");
    }
}
