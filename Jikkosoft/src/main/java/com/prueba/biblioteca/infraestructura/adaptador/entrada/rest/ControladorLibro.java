package com.prueba.biblioteca.infraestructura.adaptador.entrada.rest;

import com.prueba.biblioteca.dominio.modelo.Libro;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.LibroId;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.ISBN;
import com.prueba.biblioteca.dominio.puerto.entrada.CasoUsoLibro;
import com.prueba.biblioteca.infraestructura.adaptador.entrada.dto.RespuestaLibro;
import com.prueba.biblioteca.infraestructura.adaptador.entrada.dto.SolicitudLibro;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/libros")
@RequiredArgsConstructor
public class ControladorLibro {

    private final CasoUsoLibro casoUsoLibro;

    @PostMapping
    public ResponseEntity<RespuestaLibro> crearLibro(@Valid @RequestBody SolicitudLibro solicitud) {
        Libro libro = casoUsoLibro.crearLibro(
                ISBN.de(solicitud.getIsbn()),
                solicitud.getTitulo(),
                solicitud.getAutor(),
                solicitud.getFechaPublicacion()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(aRespuesta(libro));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RespuestaLibro> obtenerLibro(@PathVariable String id) {
        return casoUsoLibro.buscarPorId(LibroId.de(UUID.fromString(id)))
                .map(this::aRespuesta)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<RespuestaLibro>> obtenerTodosLosLibros() {
        List<RespuestaLibro> libros = casoUsoLibro.buscarTodos().stream()
                .map(this::aRespuesta)
                .collect(Collectors.toList());
        return ResponseEntity.ok(libros);
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<RespuestaLibro>> obtenerLibrosDisponibles() {
        List<RespuestaLibro> libros = casoUsoLibro.buscarLibrosDisponibles().stream()
                .map(this::aRespuesta)
                .collect(Collectors.toList());
        return ResponseEntity.ok(libros);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RespuestaLibro> actualizarLibro(
            @PathVariable String id,
            @Valid @RequestBody SolicitudLibro solicitud) {
        Libro libro = casoUsoLibro.actualizarLibro(
                LibroId.de(UUID.fromString(id)),
                solicitud.getTitulo(),
                solicitud.getAutor()
        );
        return ResponseEntity.ok(aRespuesta(libro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(@PathVariable String id) {
        casoUsoLibro.eliminarLibro(LibroId.de(UUID.fromString(id)));
        return ResponseEntity.noContent().build();
    }

    private RespuestaLibro aRespuesta(Libro libro) {
        return RespuestaLibro.builder()
                .id(libro.getId().getValor().toString())
                .isbn(libro.getIsbn().getValor())
                .titulo(libro.getTitulo())
                .autor(libro.getAutor())
                .fechaPublicacion(libro.getFechaPublicacion().toString())
                .disponible(libro.isDisponible())
                .build();
    }
}

