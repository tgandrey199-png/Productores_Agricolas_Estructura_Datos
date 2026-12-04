
package com.example.productores_agricolas.repositories;

import com.example.productores_agricolas.models.Usuario;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class UsuarioRepository {

    private final JdbcTemplate jdbc;

    public UsuarioRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private static final RowMapper<Usuario> MAPPER = (rs, fila) -> new Usuario(
            rs.getInt("id_usuario"),
            rs.getString("nombre_usuario"),
            rs.getString("correo"),
            rs.getString("contrasena_hash"),
            rs.getString("estado"),
            rs.getString("nombre_rol")
    );

    private static final String SELECT = """
            SELECT u.id_usuario, u.nombre_usuario, u.correo,
                   u.contrasena_hash, u.estado, r.nombre_rol
            FROM usuarios u
            JOIN roles r ON r.id_rol = u.id_rol
            """;

    public List<Usuario> listar() {
        return jdbc.query(
                SELECT + " ORDER BY u.id_usuario",
                MAPPER
        );
    }

    public Optional<Usuario> buscarPorId(int id) {
        return jdbc.query(
                SELECT + " WHERE u.id_usuario = ?",
                MAPPER,
                id
        ).stream().findFirst();
    }

    public Optional<Usuario> buscarPorCorreo(String correo) {
        return jdbc.query(
                SELECT + " WHERE LOWER(u.correo) = LOWER(?)",
                MAPPER,
                correo
        ).stream().findFirst();
    }

    public boolean existeCorreo(String correo) {
        String sql = """
                SELECT COUNT(*)
                FROM usuarios
                WHERE LOWER(correo) = LOWER(?)
                """;

        Integer count = jdbc.queryForObject(
                sql,
                Integer.class,
                correo
        );

        return count != null && count > 0;
    }

    public boolean existeRol(String rol) {
        String sql = """
                SELECT COUNT(*)
                FROM roles
                WHERE LOWER(nombre_rol) = LOWER(?)
                  AND LOWER(estado) = 'activo'
                """;

        Integer count = jdbc.queryForObject(
                sql,
                Integer.class,
                rol
        );

        return count != null && count > 0;
    }

    // Obtener los roles activos
    public List<String> listarRoles() {
        String sql = """
                SELECT nombre_rol
                FROM roles
                WHERE LOWER(estado) = 'activo'
                ORDER BY id_rol
                """;

        return jdbc.queryForList(sql, String.class);
    }

    public Usuario crear(
            String nombre,
            String correo,
            String contrasenaHash,
            String rol
    ) {
        String sql = """
                INSERT INTO usuarios (
                    nombre_usuario,
                    correo,
                    contrasena_hash,
                    id_rol
                )
                VALUES (
                    ?, ?, ?,
                    (SELECT id_rol
                     FROM roles
                     WHERE LOWER(nombre_rol) = LOWER(?))
                )
                RETURNING id_usuario
                """;

        Integer id = jdbc.queryForObject(
                sql,
                Integer.class,
                nombre,
                correo,
                contrasenaHash,
                rol
        );

        return buscarPorId(id).orElseThrow();
    }
}
