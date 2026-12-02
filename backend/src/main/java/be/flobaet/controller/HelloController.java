package be.flobaet.controller;

import java.util.Map;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api")
@Tag(name = "Hello")
@SecurityRequirement(name = "basicAuth")
public class HelloController {

    @GetMapping("/hello")
    @PreAuthorize("hasRole('USER')")
    @Operation(summary = "Message de bienvenue", description = "Retourne un message de test.")
    @ApiResponse(responseCode = "200", description = "Message retourné")
    @ApiResponse(responseCode = "401", description = "Non authentifié")
    @ApiResponse(responseCode = "403", description = "Rôle insuffisant")
    public Map<String, String> hello() {
        return Map.of("message", "Hello from Spring Boot");
    }
}
