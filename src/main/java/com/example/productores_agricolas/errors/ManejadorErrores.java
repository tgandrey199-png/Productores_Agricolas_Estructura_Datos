package com.example.productores_agricolas.errors;

import com.example.productores_agricolas.dto.Mensaje;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

/** Todos los errores responden { "message": "..." } con su código HTTP. */
@RestControllerAdvice
public class ManejadorErrores {

    private static final Logger log = LoggerFactory.getLogger(ManejadorErrores.class);

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Mensaje> manejar(ResponseStatusException e) {
        return ResponseEntity.status(e.getStatusCode()).body(new Mensaje(e.getReason()));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Mensaje> jsonInvalido() {
        return ResponseEntity.badRequest().body(new Mensaje("El cuerpo de la petición no es un JSON válido"));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Mensaje> datosInvalidos(MethodArgumentNotValidException e) {
        String mensaje = e.getBindingResult().getFieldErrors().isEmpty()
                ? "Datos inválidos"
                : e.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        return ResponseEntity.badRequest().body(new Mensaje(mensaje));
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Mensaje> parametroInvalido(MethodArgumentTypeMismatchException e) {
        return ResponseEntity.badRequest().body(new Mensaje("El parámetro " + e.getName() + " no es válido"));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Mensaje> integridad() {
        return ResponseEntity.badRequest().body(new Mensaje(
                "No se puede completar: hay datos inválidos o el registro está relacionado con otros"));
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Mensaje> rutaNoExiste() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Mensaje("La ruta no existe"));
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Mensaje> metodoNoPermitido() {
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(new Mensaje("Método no permitido"));
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<Mensaje> baseDeDatos(DataAccessException e) {
        log.error("Error de base de datos", e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new Mensaje("Error al consultar la base de datos"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Mensaje> inesperado(Exception e) {
        log.error("Error inesperado", e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new Mensaje("Error interno del servidor"));
    }
}
