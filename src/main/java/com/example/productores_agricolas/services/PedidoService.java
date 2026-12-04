package com.example.productores_agricolas.services;

import com.example.productores_agricolas.dto.PedidoRequest;
import com.example.productores_agricolas.models.Pedido;
import com.example.productores_agricolas.repositories.PedidoRepository;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PedidoService {

    private static final String ESTADO_POR_DEFECTO = "Pendiente";
    private static final ZoneId ZONA_MEXICO = ZoneId.of("America/Mexico_City");

    private final PedidoRepository pedidos;

    public PedidoService(PedidoRepository pedidos) {
        this.pedidos = pedidos;
    }

    public List<Pedido> listar() {
        return pedidos.listar();
    }

    public Pedido obtenerPorId(int id) {
        return pedidos.buscarPorId(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado"));
    }

    public Pedido crear(PedidoRequest request) {
        LocalDate fechaPedido = request.fechaPedido() != null ? request.fechaPedido() : LocalDate.now(ZONA_MEXICO);
        validarFechas(fechaPedido, request.fechaEntregaSolicitada());
        int id = pedidos.crear(request, fechaPedido, estadoDe(request.estadoPedido()));
        return obtenerPorId(id);
    }

    public Pedido actualizar(int id, PedidoRequest request) {
        Pedido actual = obtenerPorId(id); // 404 si no existe
        LocalDate fechaPedido = request.fechaPedido() != null ? request.fechaPedido() : actual.fechaPedido();
        validarFechas(fechaPedido, request.fechaEntregaSolicitada());
        pedidos.actualizar(id, request, fechaPedido, estadoDe(request.estadoPedido()));
        return obtenerPorId(id);
    }

    public void eliminar(int id) {
        if (!pedidos.eliminar(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado");
        }
    }

    private void validarFechas(LocalDate fechaPedido, LocalDate fechaEntrega) {
        if (fechaPedido != null && fechaEntrega != null && fechaEntrega.isBefore(fechaPedido)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La fecha de entrega no puede ser anterior a la fecha del pedido");
        }
    }

    private String estadoDe(String estado) {
        return estado == null || estado.isBlank() ? ESTADO_POR_DEFECTO : estado.trim();
    }
}
