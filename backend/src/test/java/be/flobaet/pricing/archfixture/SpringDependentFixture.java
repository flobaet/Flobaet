package be.flobaet.pricing.archfixture;

import org.springframework.core.env.Environment;

/**
 * Fixture de test volontairement dépendante de Spring : prouve que la règle de
 * {@code PricingArchitectureTests} détecte une violation. Elle ne porte aucune
 * annotation Spring, pour ne pas être enregistrée comme bean par le scan de composants.
 */
public class SpringDependentFixture {

    private Environment environment;
}
