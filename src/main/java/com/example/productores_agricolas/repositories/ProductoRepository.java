package com.example.productores_agricolas.repositories;

import com.example.productores_agricolas.dto.ProductoRequest;
import com.example.productores_agricolas.models.Producto;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class ProductoRepository {

    private final JdbcTemplate jdbc;

    public ProductoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Producto> MAPPER = (rs, fila) -> new Producto(
            rs.getInt("IDProducto"),
            rs.getString("Nombre_producto"),
            rs.getString("Descripcion"),
            rs.getString("Unidad_medida"),
            rs.getString("Temporada_produccion"),
            rs.getString("Estado"),
            rs.getObject("IDCategoria", Integer.class));

    private static final String SELECT = """
            SELECT IDProducto, Nombre_producto, Descripcion, Unidad_medida,
                   Temporada_produccion, Estado, IDCategoria
            FROM Productos
            """;

    public List<Producto> listar() {
        return jdbc.query(SELECT + " ORDER BY IDProducto", MAPPER);
    }

    public Optional<Producto> buscarPorId(int id) {
        return jdbc.query(SELECT + " WHERE IDProducto = ?", MAPPER, id).stream().findFirst();
    }

    public int crear(ProductoRequest p, String estado) {
        String sql = """
                INSERT INTO Productos (Nombre_producto, Descripcion, Unidad_medida,
                                       Temporada_produccion, Estado, IDCategoria)
                VALUES (?, ?, ?, ?, ?, ?)
                RETURNING IDProducto
                """;
        return jdbc.queryForObject(sql, Integer.class,
                p.nombreProducto(), p.descripcion(), p.unidadMedida(),
                p.temporadaProduccion(), estado, p.idCategoria());
    }

    public boolean actualizar(int id, ProductoRequest p, String estado) {
        String sql = """
                UPDATE Productos
                SET Nombre_producto = ?, Descripcion = ?, Unidad_medida = ?,
                    Temporada_produccion = ?, Estado = ?, IDCategoria = ?
                WHERE IDProducto = ?
                """;
        return jdbc.update(sql,
                p.nombreProducto(), p.descripcion(), p.unidadMedida(),
                p.temporadaProduccion(), estado, p.idCategoria(), id) > 0;
    }

    public boolean eliminar(int id) {
        return jdbc.update("DELETE FROM Productos WHERE IDProducto = ?", id) > 0;
    }

    public boolean existeCategoria(int idCategoria) {
        Integer total = jdbc.queryForObject(
                "SELECT COUNT(*) FROM Categoria_Producto WHERE IDCategoria = ?", Integer.class, idCategoria);
        return total != null && total > 0;
    }
}
