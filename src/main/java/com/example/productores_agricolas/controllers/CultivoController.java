package com.example.productores_agricolas.controllers;

import com.example.productores_agricolas.dto.CultivoRequest;
import com.example.productores_agricolas.models.Cultivo;
import com.example.productores_agricolas.security.RequiereRol;
import com.example.productores_agricolas.security.Roles;
import com.example.productores_agricolas.services.CultivoService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/cultivos", "/api/Cultivos"})
public class CultivoController {

    private final CultivoService cultivoService;

    public CultivoController(CultivoService cultivoService) {
        this.cultivoService = cultivoService;
    }

    @GetMapping
    public List<Cultivo> listar() {
        return cultivoService.listar();
    }

    @GetMapping("/{id}")
    public Cultivo obtenerPorId(@PathVariable int id) {
        return cultivoService.obtenerPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @RequiereRol({Roles.ADMIN, Roles.AGRICULTOR})
    public Cultivo crear(@Valid @RequestBody CultivoRequest request) {
        return cultivoService.crear(request);
    }

    @PutMapping("/{id}")
    @RequiereRol({Roles.ADMIN, Roles.AGRICULTOR})
    public Cultivo actualizar(@PathVariable int id, @Valid @RequestBody CultivoRequest request) {
        return cultivoService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @RequiereRol(Roles.ADMIN)
    public void eliminar(@PathVariable int id) {
        cultivoService.eliminar(id);
    }
}
