package be.flobaet.pricing;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PricingSmokeTests {

    @ParameterizedTest
    @ValueSource(strings = { "rate", "mortality", "annuity", "insurance", "premium", "reserve", "interpolation",
            "slice" })
    void subPackageExists(String subPackage) throws ClassNotFoundException {
        Class<?> packageInfo = Class.forName("be.flobaet.pricing." + subPackage + ".package-info");

        assertThat(packageInfo.getPackageName()).isEqualTo("be.flobaet.pricing." + subPackage);
    }
}
