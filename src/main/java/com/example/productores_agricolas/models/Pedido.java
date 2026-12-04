package com.example.productores_agricolas.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.LocalDate;

public record Pedido(
        @JsonProperty("IDPedido") int id,
        @JsonProperty("Fecha_pedido") LocalDate fechaPedido,
        @JsonProperty("Fecha_entrega_solicitada") LocalDate fechaEntregaSolicitada,
        @JsonProperty("Calle_entrega") String calleEntrega,
        @JsonProperty("Num_calle_entrega") String numCalleEntrega,
        @JsonProperty("Colonia_entrega") String coloniaEntrega,
        @JsonProperty("CP_entrega") String cpEntrega,
        @JsonProperty("Importe_total") BigDecimal importeTotal,
        @JsonProperty("Estado_pedido") String estadoPedido,
        @JsonProperty("Observaciones") String observaciones,
        @JsonProperty("Precio_unitario") BigDecimal precioUnitario,
        @JsonProperty("IDClientes") Integer idCliente) {
}
