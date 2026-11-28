package com.example.productores_agricolas.models;

public record Usuario(
        int id,
        String nombre,
        String correo,
        String contrasenaHash,
        String estado,
        String rol) {
}
