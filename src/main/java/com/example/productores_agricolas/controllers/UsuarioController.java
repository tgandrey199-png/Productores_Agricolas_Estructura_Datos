package com.example.productores_agricolas.controllers;

import com.example.productores_agricolas.dto.UsuarioResponse;
import com.example.productores_agricolas.security.RequiereRol;
import com.example.productores_agricolas.security.Roles;
import com.example.productores_agricolas.services.UsuarioService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Los usuarios se crean con POST /api/auth/registro (contraseña con BCrypt). */
@RestController
@RequestMapping({"/api/usuarios", "/api/Usuario"})
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    @RequiereRol(Roles.ADMIN)
    public List<UsuarioResponse> listar() {
        return usuarioService.listar();
    }

    @GetMapping("/{id}")
    @RequiereRol(Roles.ADMIN)
    public UsuarioResponse obtenerPorId(@PathVariable int id) {
        return usuarioService.obtenerPorId(id);
    }
}
