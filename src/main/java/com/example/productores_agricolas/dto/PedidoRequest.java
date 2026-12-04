package com.example.productores_agricolas.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record PedidoRequest(
        @JsonProperty("Fecha_pedido")
        LocalDate fechaPedido,

        @JsonProperty("Fecha_entrega_solicitada")
        LocalDate fechaEntregaSolicitada,

        @JsonProperty("Calle_entrega")
        @NotBlank(message = "La calle de entrega es obligatoria")
        String calleEntrega,

        @JsonProperty("Num_calle_entrega")
        String numCalleEntrega,

        @JsonProperty("Colonia_entrega")
        @NotBlank(message = "La colonia de entrega es obligatoria")
        String coloniaEntrega,

        @JsonProperty("CP_entrega")
        @Size(max = 10, message = "El código postal no es válido")
        String cpEntrega,

        @JsonProperty("Importe_total")
        @NotNull(message = "El importe total es obligatorio")
        @PositiveOrZero(message = "El importe total no puede ser negativo")
        BigDecimal importeTotal,

        @JsonProperty("Estado_pedido")
        String estadoPedido,

        @JsonProperty("Observaciones")
        String observaciones,

        @JsonProperty("Precio_unitario")
        @PositiveOrZero(message = "El precio unitario no puede ser negativo")
        BigDecimal precioUnitario,

        @JsonProperty("IDClientes")
        @NotNull(message = "El cliente es obligatorio")
        @Positive(message = "El cliente no es válido")
        Integer idCliente) {
}
