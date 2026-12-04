package com.example.productores_agricolas.repositories;

import com.example.productores_agricolas.dto.PedidoRequest;
import com.example.productores_agricolas.models.Pedido;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class PedidoRepository {

    private final JdbcTemplate jdbc;

    public PedidoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Pedido> MAPPER = (rs, fila) -> new Pedido(
            rs.getInt("IDPedido"),
            rs.getObject("Fecha_pedido", LocalDate.class),
            rs.getObject("Fecha_entrega_solicitada", LocalDate.class),
            rs.getString("Calle_entrega"),
            rs.getString("Num_calle_entrega"),
            rs.getString("Colonia_entrega"),
            rs.getString("CP_entrega"),
            rs.getBigDecimal("Importe_total"),
            rs.getString("Estado_pedido"),
            rs.getString("Observaciones"),
            rs.getBigDecimal("Precio_unitario"),
            rs.getObject("IDClientes", Integer.class));

    private static final String SELECT = """
            SELECT IDPedido, Fecha_pedido, Fecha_entrega_solicitada, Calle_entrega, Num_calle_entrega,
                   Colonia_entrega, CP_entrega, Importe_total, Estado_pedido, Observaciones,
                   Precio_unitario, IDClientes
            FROM Pedidos
            """;

    public List<Pedido> listar() {
        return jdbc.query(SELECT + " ORDER BY IDPedido", MAPPER);
    }

    public Optional<Pedido> buscarPorId(int id) {
        return jdbc.query(SELECT + " WHERE IDPedido = ?", MAPPER, id).stream().findFirst();
    }

    public int crear(PedidoRequest p, LocalDate fechaPedido, String estado) {
        String sql = """
                INSERT INTO Pedidos (Fecha_pedido, Fecha_entrega_solicitada, Calle_entrega, Num_calle_entrega,
                                     Colonia_entrega, CP_entrega, Importe_total, Estado_pedido, Observaciones,
                                     Precio_unitario, IDClientes)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                RETURNING IDPedido
                """;
        return jdbc.queryForObject(sql, Integer.class,
                fechaPedido, p.fechaEntregaSolicitada(), p.calleEntrega(), p.numCalleEntrega(),
                p.coloniaEntrega(), p.cpEntrega(), p.importeTotal(), estado, p.observaciones(),
                p.precioUnitario(), p.idCliente());
    }

    public boolean actualizar(int id, PedidoRequest p, LocalDate fechaPedido, String estado) {
        String sql = """
                UPDATE Pedidos
                SET Fecha_pedido = ?, Fecha_entrega_solicitada = ?, Calle_entrega = ?, Num_calle_entrega = ?,
                    Colonia_entrega = ?, CP_entrega = ?, Importe_total = ?, Estado_pedido = ?,
                    Observaciones = ?, Precio_unitario = ?, IDClientes = ?
                WHERE IDPedido = ?
                """;
        return jdbc.update(sql,
                fechaPedido, p.fechaEntregaSolicitada(), p.calleEntrega(), p.numCalleEntrega(),
                p.coloniaEntrega(), p.cpEntrega(), p.importeTotal(), estado, p.observaciones(),
                p.precioUnitario(), p.idCliente(), id) > 0;
    }

    public boolean eliminar(int id) {
        return jdbc.update("DELETE FROM Pedidos WHERE IDPedido = ?", id) > 0;
    }
}
