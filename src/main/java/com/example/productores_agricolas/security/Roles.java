package com.example.productores_agricolas.security;

/**
 * Nombres de los roles tal como están en la tabla roles (columna nombre_rol).
 * Se comparan sin importar mayúsculas/minúsculas.
 */
public final class Roles {

    public static final String ADMIN = "admin";
    public static final String AGRICULTOR = "Agricultores";
    public static final String COMPRADOR = "Compradores";

    /** Rol que recibe quien se registra sin indicar uno. */
    public static final String POR_DEFECTO = AGRICULTOR;

    private Roles() {
    }
}
