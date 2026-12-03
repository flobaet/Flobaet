package be.flobaet.controller;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;

import be.flobaet.AbstractControllerTest;

class HelloControllerTests extends AbstractControllerTest {

    @Test
    void helloReturnsMessageWhenUserHasRoleUser() throws Exception {
        mockMvc.perform(get("/api/hello").with(user("u").roles("USER")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Hello from Spring Boot"));
    }

    @Test
    void helloReturns401WhenNotAuthenticated() throws Exception {
        mockMvc.perform(get("/api/hello")).andExpect(status().isUnauthorized());
    }

    @Test
    void helloReturns403WhenRoleIsInsufficient() throws Exception {
        mockMvc.perform(get("/api/hello").with(user("u").roles("GUEST")))
                .andExpect(status().isForbidden());
    }

    @Test
    void actuatorHealthIsPublic() throws Exception {
        mockMvc.perform(get("/actuator/health")).andExpect(status().isOk());
    }
}
