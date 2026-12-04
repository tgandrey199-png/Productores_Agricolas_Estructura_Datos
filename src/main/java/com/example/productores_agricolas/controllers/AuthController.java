
package com.example.productores_agricolas.controllers;

import com.example.productores_agricolas.dto.LoginRequest;
import com.example.productores_agricolas.dto.LoginResponse;
import com.example.productores_agricolas.dto.RegistroRequest;
import com.example.productores_agricolas.dto.UsuarioResponse;
import com.example.productores_agricolas.dto.UsuarioToken;
import com.example.productores_agricolas.services.AuthService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Registrar usuario
    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse registrar(
            @Valid @RequestBody RegistroRequest request
    ) {
        return authService.registrar(request);
    }

    // Iniciar sesión
    @PostMapping("/login")
    public LoginResponse login(
            @Valid @RequestBody LoginRequest request
    ) {
        return authService.login(request);
    }

    // Obtener información del usuario autenticado
    @GetMapping("/yo")
    public UsuarioResponse yo(
            @RequestAttribute("usuario") UsuarioToken usuario
    ) {
        return authService.yo(usuario.id());
    }

    // Obtener los roles disponibles
    @GetMapping("/roles")
    public List<String> listarRoles() {
        return authService.listarRoles();
    }
}
