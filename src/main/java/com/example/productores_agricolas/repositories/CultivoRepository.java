package com.example.productores_agricolas.repositories;

import com.example.productores_agricolas.dto.CultivoRequest;
import com.example.productores_agricolas.models.Cultivo;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class CultivoRepository {

    private final JdbcTemplate jdbc;

    public CultivoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Cultivo> MAPPER = (rs, fila) -> new Cultivo(
            rs.getInt("IDCultivo"),
            rs.getObject("Fecha_siembra", java.time.LocalDate.class),
            rs.getObject("Fecha_estimada_cosecha", java.time.LocalDate.class),
            rs.getBigDecimal("Superficie_sembrada"),
            rs.getBigDecimal("Cantidad_semillas"),
            rs.getString("Estado_cultivo"),
            rs.getObject("IDTerreno", Integer.class),
            rs.getObject("IDTipo_cultivo", Integer.class));

    private static final String SELECT = """
            SELECT IDCultivo, Fecha_siembra, Fecha_estimada_cosecha, Superficie_sembrada,
                   Cantidad_semillas, Estado_cultivo, IDTerreno, IDTipo_cultivo
            FROM Cultivos
            """;

    public List<Cultivo> listar() {
        return jdbc.query(SELECT + " ORDER BY IDCultivo", MAPPER);
    }

    public Optional<Cultivo> buscarPorId(int id) {
        return jdbc.query(SELECT + " WHERE IDCultivo = ?", MAPPER, id).stream().findFirst();
    }

    public int crear(CultivoRequest c, String estado) {
        String sql = """
                INSERT INTO Cultivos (Fecha_siembra, Fecha_estimada_cosecha, Superficie_sembrada,
                                      Cantidad_semillas, Estado_cultivo, IDTerreno, IDTipo_cultivo)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                RETURNING IDCultivo
                """;
        return jdbc.queryForObject(sql, Integer.class,
                c.fechaSiembra(), c.fechaEstimadaCosecha(), c.superficieSembrada(),
                c.cantidadSemillas(), estado, c.idTerreno(), c.idTipoCultivo());
    }

    public boolean actualizar(int id, CultivoRequest c, String estado) {
        String sql = """
                UPDATE Cultivos
                SET Fecha_siembra = ?, Fecha_estimada_cosecha = ?, Superficie_sembrada = ?,
                    Cantidad_semillas = ?, Estado_cultivo = ?, IDTerreno = ?, IDTipo_cultivo = ?
                WHERE IDCultivo = ?
                """;
        return jdbc.update(sql,
                c.fechaSiembra(), c.fechaEstimadaCosecha(), c.superficieSembrada(),
                c.cantidadSemillas(), estado, c.idTerreno(), c.idTipoCultivo(), id) > 0;
    }

    public boolean eliminar(int id) {
        return jdbc.update("DELETE FROM Cultivos WHERE IDCultivo = ?", id) > 0;
    }
}
