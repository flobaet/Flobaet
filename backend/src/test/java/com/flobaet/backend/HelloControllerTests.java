package com.flobaet.backend;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HelloControllerTests {

    @Test
    void helloReturnsMessage() {
        assertThat(new HelloController().hello()).containsEntry("message", "Hello from Spring Boot");
    }
}
