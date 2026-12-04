package com.example.productores_agricolas.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/** Lo que entra para crear o editar un producto. */
public record ProductoRequest(
        @JsonProperty("Nombre_producto")
        @NotBlank(message = "El nombre del producto es obligatorio")
        @Size(max = 100, message = "El nombre no puede tener más de 100 caracteres")
        String nombreProducto,

        @JsonProperty("Descripcion")
        @Size(max = 250, message = "La descripción no puede tener más de 250 caracteres")
        String descripcion,

        @JsonProperty("Unidad_medida")
        @NotBlank(message = "La unidad de medida es obligatoria")
        String unidadMedida,

        @JsonProperty("Temporada_produccion")
        String temporadaProduccion,

        @JsonProperty("Estado")
        String estado,

        @JsonProperty("IDCategoria")
        @NotNull(message = "La categoría es obligatoria")
        @Positive(message = "La categoría no es válida")
        Integer idCategoria) {
}
