package com.example.productores_agricolas.dto;

public record LoginResponse(
        String token,
        UsuarioResponse user) {
}