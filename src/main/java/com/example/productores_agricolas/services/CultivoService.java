package com.example.productores_agricolas.services;

import com.example.productores_agricolas.dto.CultivoRequest;
import com.example.productores_agricolas.models.Cultivo;
import com.example.productores_agricolas.repositories.CultivoRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CultivoService {

    private static final String ESTADO_POR_DEFECTO = "Sembrado";

    private final CultivoRepository cultivos;

    public CultivoService(CultivoRepository cultivos) {
        this.cultivos = cultivos;
    }

    public List<Cultivo> listar() {
        return cultivos.listar();
    }

    public Cultivo obtenerPorId(int id) {
        return cultivos.buscarPorId(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cultivo no encontrado"));
    }

    public Cultivo crear(CultivoRequest request) {
        validarFechas(request);
        int id = cultivos.crear(request, estadoDe(request.estadoCultivo()));
        return obtenerPorId(id);
    }

    public Cultivo actualizar(int id, CultivoRequest request) {
        obtenerPorId(id); // 404 si no existe
        validarFechas(request);
        cultivos.actualizar(id, request, estadoDe(request.estadoCultivo()));
        return obtenerPorId(id);
    }

    public void eliminar(int id) {
        if (!cultivos.eliminar(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cultivo no encontrado");
        }
    }

    private void validarFechas(CultivoRequest request) {
        if (request.fechaEstimadaCosecha() != null
                && request.fechaEstimadaCosecha().isBefore(request.fechaSiembra())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La fecha estimada de cosecha no puede ser anterior a la fecha de siembra");
        }
    }

    private String estadoDe(String estado) {
        return estado == null || estado.isBlank() ? ESTADO_POR_DEFECTO : estado.trim();
    }
}
