package com.example.productores_agricolas.services;

import com.example.productores_agricolas.dto.ProductoRequest;
import com.example.productores_agricolas.models.Producto;
import com.example.productores_agricolas.repositories.ProductoRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductoService {

    private static final String ESTADO_POR_DEFECTO = "Activo";

    private final ProductoRepository productos;

    public ProductoService(ProductoRepository productos) {
        this.productos = productos;
    }

    public List<Producto> listar() {
        return productos.listar();
    }

    public Producto obtenerPorId(int id) {
        return productos.buscarPorId(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
    }

    public Producto crear(ProductoRequest request) {
        validarCategoria(request.idCategoria());
        int id = productos.crear(request, estadoDe(request.estado()));
        return obtenerPorId(id);
    }

    public Producto actualizar(int id, ProductoRequest request) {
        obtenerPorId(id); // 404 si no existe
        validarCategoria(request.idCategoria());
        productos.actualizar(id, request, estadoDe(request.estado()));
        return obtenerPorId(id);
    }

    public void eliminar(int id) {
        if (!productos.eliminar(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado");
        }
    }

    private void validarCategoria(int idCategoria) {
        if (!productos.existeCategoria(idCategoria)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La categoría no existe");
        }
    }

    private String estadoDe(String estado) {
        return estado == null || estado.isBlank() ? ESTADO_POR_DEFECTO : estado.trim();
    }
}
