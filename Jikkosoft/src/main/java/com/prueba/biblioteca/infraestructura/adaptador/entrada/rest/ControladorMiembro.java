package com.prueba.biblioteca.infraestructura.adaptador.entrada.rest;

import com.prueba.biblioteca.dominio.modelo.Miembro;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.CorreoElectronico;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.MiembroId;
import com.prueba.biblioteca.dominio.puerto.entrada.CasoUsoMiembro;
import com.prueba.biblioteca.infraestructura.adaptador.entrada.dto.RespuestaMiembro;
import com.prueba.biblioteca.infraestructura.adaptador.entrada.dto.SolicitudMiembro;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/miembros")
@RequiredArgsConstructor
public class ControladorMiembro {

    private final CasoUsoMiembro casoUsoMiembro;

    @PostMapping
    public ResponseEntity<RespuestaMiembro> registrarMiembro(@Valid @RequestBody SolicitudMiembro solicitud) {
        Miembro miembro = casoUsoMiembro.registrarMiembro(
                solicitud.getNombre(),
                CorreoElectronico.de(solicitud.getCorreoElectronico())
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(aRespuesta(miembro));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RespuestaMiembro> obtenerMiembro(@PathVariable String id) {
        return casoUsoMiembro.buscarPorId(MiembroId.de(UUID.fromString(id)))
                .map(this::aRespuesta)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<RespuestaMiembro>> obtenerTodosLosMiembros() {
        List<RespuestaMiembro> miembros = casoUsoMiembro.buscarTodos().stream()
                .map(this::aRespuesta)
                .collect(Collectors.toList());
        return ResponseEntity.ok(miembros);
    }

    @GetMapping("/activos")
    public ResponseEntity<List<RespuestaMiembro>> obtenerMiembrosActivos() {
        List<RespuestaMiembro> miembros = casoUsoMiembro.buscarMiembrosActivos().stream()
                .map(this::aRespuesta)
                .collect(Collectors.toList());
        return ResponseEntity.ok(miembros);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RespuestaMiembro> actualizarMiembro(
            @PathVariable String id,
            @Valid @RequestBody SolicitudMiembro solicitud) {
        Miembro miembro = casoUsoMiembro.actualizarMiembro(
                MiembroId.de(UUID.fromString(id)),
                solicitud.getNombre(),
                CorreoElectronico.de(solicitud.getCorreoElectronico())
        );
        return ResponseEntity.ok(aRespuesta(miembro));
    }

    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<RespuestaMiembro> desactivarMiembro(@PathVariable String id) {
        Miembro miembro = casoUsoMiembro.desactivarMiembro(MiembroId.de(UUID.fromString(id)));
        return ResponseEntity.ok(aRespuesta(miembro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMiembro(@PathVariable String id) {
        casoUsoMiembro.eliminarMiembro(MiembroId.de(UUID.fromString(id)));
        return ResponseEntity.noContent().build();
    }

    private RespuestaMiembro aRespuesta(Miembro miembro) {
        return RespuestaMiembro.builder()
                .id(miembro.getId().getValor().toString())
                .nombre(miembro.getNombre())
                .correoElectronico(miembro.getCorreoElectronico().getValor())
                .fechaRegistro(miembro.getFechaRegistro().toString())
                .activo(miembro.isActivo())
                .build();
    }
}