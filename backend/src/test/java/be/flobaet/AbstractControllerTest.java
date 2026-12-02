package be.flobaet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

/** Base des tests de contrôleur : contexte partagé avec les tests d'intégration + MockMvc. */
public abstract class AbstractControllerTest extends AbstractIntegrationTest {

    @Autowired
    protected MockMvc mockMvc;
}
