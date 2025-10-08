package com.prueba.biblioteca.infraestructura.adaptador.entrada.rest;

import com.prueba.biblioteca.dominio.excepcion.LibroNoDisponibleExcepcion;
import com.prueba.biblioteca.dominio.excepcion.LibroNoEncontradoExcepcion;
import com.prueba.biblioteca.dominio.excepcion.PrestamoNoEncontradoExcepcion;
import com.prueba.biblioteca.dominio.excepcion.MiembroNoEncontradoExcepcion;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class ManejadorGlobalExcepciones {

    @ExceptionHandler(LibroNoEncontradoExcepcion.class)
    public ResponseEntity<RespuestaError> manejarLibroNoEncontrado(LibroNoEncontradoExcepcion ex) {
        log.error("Libro no encontrado: {}", ex.getMessage());
        RespuestaError error = RespuestaError.builder()
                .marcaTiempo(LocalDateTime.now())
                .estado(HttpStatus.NOT_FOUND.value())
                .error("No Encontrado")
                .mensaje(ex.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(MiembroNoEncontradoExcepcion.class)
    public ResponseEntity<RespuestaError> manejarMiembroNoEncontrado(MiembroNoEncontradoExcepcion ex) {
        log.error("Miembro no encontrado: {}", ex.getMessage());
        RespuestaError error = RespuestaError.builder()
                .marcaTiempo(LocalDateTime.now())
                .estado(HttpStatus.NOT_FOUND.value())
                .error("No Encontrado")
                .mensaje(ex.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(PrestamoNoEncontradoExcepcion.class)
    public ResponseEntity<RespuestaError> manejarPrestamoNoEncontrado(PrestamoNoEncontradoExcepcion ex) {
        log.error("Préstamo no encontrado: {}", ex.getMessage());
        RespuestaError error = RespuestaError.builder()
                .marcaTiempo(LocalDateTime.now())
                .estado(HttpStatus.NOT_FOUND.value())
                .error("No Encontrado")
                .mensaje(ex.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(LibroNoDisponibleExcepcion.class)
    public ResponseEntity<RespuestaError> manejarLibroNoDisponible(LibroNoDisponibleExcepcion ex) {
        log.error("Libro no disponible: {}", ex.getMessage());
        RespuestaError error = RespuestaError.builder()
                .marcaTiempo(LocalDateTime.now())
                .estado(HttpStatus.CONFLICT.value())
                .error("Conflicto")
                .mensaje(ex.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<RespuestaError> manejarArgumentoIlegal(IllegalArgumentException ex) {
        log.error("Argumento inválido: {}", ex.getMessage());
        RespuestaError error = RespuestaError.builder()
                .marcaTiempo(LocalDateTime.now())
                .estado(HttpStatus.BAD_REQUEST.value())
                .error("Solicitud Incorrecta")
                .mensaje(ex.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<RespuestaError> manejarEstadoIlegal(IllegalStateException ex) {
        log.error("Estado inválido: {}", ex.getMessage());
        RespuestaError error = RespuestaError.builder()
                .marcaTiempo(LocalDateTime.now())
                .estado(HttpStatus.CONFLICT.value())
                .error("Conflicto")
                .mensaje(ex.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RespuestaError> manejarValidacion(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String nombreCampo = ((FieldError) error).getField();
            String mensajeError = error.getDefaultMessage();
            errores.put(nombreCampo, mensajeError);
        });

        RespuestaError error = RespuestaError.builder()
                .marcaTiempo(LocalDateTime.now())
                .estado(HttpStatus.BAD_REQUEST.value())
                .error("Validación Fallida")
                .mensaje("Parámetros de entrada inválidos")
                .erroresValidacion(errores)
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<RespuestaError> manejarExcepcionGenerica(Exception ex) {
        log.error("Error inesperado: ", ex);
        RespuestaError error = RespuestaError.builder()
                .marcaTiempo(LocalDateTime.now())
                .estado(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error("Error Interno del Servidor")
                .mensaje("Ocurrió un error inesperado")
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    @lombok.Data
    @lombok.Builder
    @lombok.NoArgsConstructor
    @lombok.AllArgsConstructor
    private static class RespuestaError {
        private LocalDateTime marcaTiempo;
        private int estado;
        private String error;
        private String mensaje;
        private Map<String, String> erroresValidacion;
    }
}