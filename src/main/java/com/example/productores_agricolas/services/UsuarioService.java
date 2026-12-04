package com.example.productores_agricolas.services;

import com.example.productores_agricolas.dto.CreateUsuarioRequest;
import com.example.productores_agricolas.models.Usuario;
import com.example.productores_agricolas.structures.MiListaLigada;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final MiListaLigada<Usuario> usuarios = new MiListaLigada<>();
    private int nextId = 1;

    public UsuarioService() {
        // Los 3 registros de ejemplo obligatorios
        crearUsuarioInterno("juanP", "juan@mail.com", "hash123", "usuario");
        crearUsuarioInterno("mariaG", "maria@mail.com", "hash456", "usuario");
        crearUsuarioInterno("carlosR", "carlos@mail.com", "hash789", "usuario");
    }

    private void crearUsuarioInterno(String nombre, String correo, String pass, String rol) {
        Usuario u = new Usuario(
                nextId++,
                nombre,
                correo,
                pass,
                "ACTIVO",
                rol
        );
        usuarios.agregar(u);
    }

    public List<Usuario> obtenerTodos() {
        return usuarios.toList();
    }

    public Usuario obtenerPorId(Long id) {
        if (id == null) {
            return null;
        }
        return usuarios.toList().stream()
                .filter(u -> u.id() == id.intValue())
                .findFirst()
                .orElse(null);
    }

    public Usuario crear(CreateUsuarioRequest req) {
        Usuario u = new Usuario(
                nextId++,
                req.getNombreUsuario(),
                req.getCorreo(),
                "hash_de_" + req.getContrasena(),
                "ACTIVO",
                "usuario"
        );

        usuarios.agregar(u);
        return u;
    }
}