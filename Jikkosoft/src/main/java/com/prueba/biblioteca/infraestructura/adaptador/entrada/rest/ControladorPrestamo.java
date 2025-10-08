package com.prueba.biblioteca.infraestructura.adaptador.entrada.rest;

import com.prueba.biblioteca.dominio.modelo.Prestamo;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.LibroId;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.MiembroId;
import com.prueba.biblioteca.dominio.puerto.entrada.CasoUsoPrestamo;
import com.prueba.biblioteca.infraestructura.adaptador.entrada.dto.RespuestaPrestamo;
import com.prueba.biblioteca.infraestructura.adaptador.entrada.dto.SolicitudPrestamo;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/prestamos")
@RequiredArgsConstructor
public class ControladorPrestamo {

    private final CasoUsoPrestamo casoUsoPrestamo;

    @PostMapping
    public ResponseEntity<RespuestaPrestamo> prestarLibro(@Valid @RequestBody SolicitudPrestamo solicitud) {
        Prestamo prestamo = casoUsoPrestamo.prestarLibro(
                LibroId.de(UUID.fromString(solicitud.getLibroId())),
                MiembroId.de(UUID.fromString(solicitud.getMiembroId()))
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(aRespuesta(prestamo));
    }

    @PatchMapping("/{id}/devolver")
    public ResponseEntity<RespuestaPrestamo> devolverLibro(@PathVariable Long id) {
        Prestamo prestamo = casoUsoPrestamo.devolverLibro(id);
        return ResponseEntity.ok(aRespuesta(prestamo));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RespuestaPrestamo> obtenerPrestamo(@PathVariable Long id) {
        return casoUsoPrestamo.buscarPorId(id)
                .map(this::aRespuesta)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/miembro/{miembroId}")
    public ResponseEntity<List<RespuestaPrestamo>> obtenerPrestamosPorMiembro(@PathVariable String miembroId) {
        List<RespuestaPrestamo> prestamos = casoUsoPrestamo.buscarPorMiembroId(
                        MiembroId.de(UUID.fromString(miembroId)))
                .stream()
                .map(this::aRespuesta)
                .collect(Collectors.toList());
        return ResponseEntity.ok(prestamos);
    }

    @GetMapping("/activos")
    public ResponseEntity<List<RespuestaPrestamo>> obtenerPrestamosActivos() {
        List<RespuestaPrestamo> prestamos = casoUsoPrestamo.buscarPrestamosActivos().stream()
                .map(this::aRespuesta)
                .collect(Collectors.toList());
        return ResponseEntity.ok(prestamos);
    }

    @GetMapping("/vencidos")
    public ResponseEntity<List<RespuestaPrestamo>> obtenerPrestamosVencidos() {
        List<RespuestaPrestamo> prestamos = casoUsoPrestamo.buscarPrestamosVencidos().stream()
                .map(this::aRespuesta)
                .collect(Collectors.toList());
        return ResponseEntity.ok(prestamos);
    }

    private RespuestaPrestamo aRespuesta(Prestamo prestamo) {
        return RespuestaPrestamo.builder()
                .id(prestamo.getId())
                .libroId(prestamo.getLibroId().getValor().toString())
                .miembroId(prestamo.getMiembroId().getValor().toString())
                .fechaPrestamo(prestamo.getFechaPrestamo().toString())
                .fechaVencimiento(prestamo.getFechaVencimiento().toString())
                .fechaDevolucion(prestamo.obtenerFechaDevolucion().map(Object::toString).orElse(null))
                .vencido(prestamo.estaVencido())
                .build();
    }
}
