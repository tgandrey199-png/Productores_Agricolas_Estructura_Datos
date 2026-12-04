package com.example.productores_agricolas.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import java.time.LocalDate;

public record CultivoRequest(
        @JsonProperty("Fecha_siembra")
        @NotNull(message = "La fecha de siembra es obligatoria")
        LocalDate fechaSiembra,

        @JsonProperty("Fecha_estimada_cosecha")
        LocalDate fechaEstimadaCosecha,

        @JsonProperty("Superficie_sembrada")
        @NotNull(message = "La superficie sembrada es obligatoria")
        @Positive(message = "La superficie sembrada debe ser mayor a 0")
        BigDecimal superficieSembrada,

        @JsonProperty("Cantidad_semillas")
        @PositiveOrZero(message = "La cantidad de semillas no puede ser negativa")
        BigDecimal cantidadSemillas,

        @JsonProperty("Estado_cultivo")
        String estadoCultivo,

        @JsonProperty("IDTerreno")
        @NotNull(message = "El terreno es obligatorio")
        @Positive(message = "El terreno no es válido")
        Integer idTerreno,

        @JsonProperty("IDTipo_cultivo")
        @NotNull(message = "El tipo de cultivo es obligatorio")
        @Positive(message = "El tipo de cultivo no es válido")
        Integer idTipoCultivo) {
}
