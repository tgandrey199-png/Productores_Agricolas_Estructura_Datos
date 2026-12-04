package com.example.productores_agricolas.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.NotBlank;

/**
 * Acepta el formato de clase { email, password } y también el del frontend { usuario, contrasena }.
 */
public record LoginRequest(
        @JsonAlias({"usuario", "correo"})
        @NotBlank(message = "El campo email es obligatorio") String email,
        @JsonAlias({"contrasena"})
        @NotBlank(message = "El campo password es obligatorio") String password,
        String role) {
}
