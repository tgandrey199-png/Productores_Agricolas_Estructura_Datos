package com.example.productores_agricolas.models;

import com.fasterxml.jackson.annotation.JsonProperty;

/** Lo que sale de la API. Las llaves JSON son los nombres de columna que usa el frontend. */
public record Producto(
        @JsonProperty("IDProducto") int id,
        @JsonProperty("Nombre_producto") String nombreProducto,
        @JsonProperty("Descripcion") String descripcion,
        @JsonProperty("Unidad_medida") String unidadMedida,
        @JsonProperty("Temporada_produccion") String temporadaProduccion,
        @JsonProperty("Estado") String estado,
        @JsonProperty("IDCategoria") Integer idCategoria) {
}
