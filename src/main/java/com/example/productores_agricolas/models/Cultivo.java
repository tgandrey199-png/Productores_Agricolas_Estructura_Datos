package com.example.productores_agricolas.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.LocalDate;

public record Cultivo(
        @JsonProperty("IDCultivo") int id,
        @JsonProperty("Fecha_siembra") LocalDate fechaSiembra,
        @JsonProperty("Fecha_estimada_cosecha") LocalDate fechaEstimadaCosecha,
        @JsonProperty("Superficie_sembrada") BigDecimal superficieSembrada,
        @JsonProperty("Cantidad_semillas") BigDecimal cantidadSemillas,
        @JsonProperty("Estado_cultivo") String estadoCultivo,
        @JsonProperty("IDTerreno") Integer idTerreno,
        @JsonProperty("IDTipo_cultivo") Integer idTipoCultivo) {
}
