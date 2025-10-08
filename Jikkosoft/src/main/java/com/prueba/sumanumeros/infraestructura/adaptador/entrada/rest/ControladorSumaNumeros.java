package com.prueba.sumanumeros.infraestructura.adaptador.entrada.rest;

import com.prueba.sumanumeros.aplicacion.servicio.ServicioSumaNumeros;
import com.prueba.sumanumeros.infraestructura.adaptador.entrada.dto.RespuestaSumaNumeros;
import com.prueba.sumanumeros.infraestructura.adaptador.entrada.dto.SolicitudSumaNumeros;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Endpoint suma
 *
 */
@RestController
@RequestMapping("/api/suma-numeros")
public class ControladorSumaNumeros {

    private final ServicioSumaNumeros servicio;

    public ControladorSumaNumeros(ServicioSumaNumeros servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public ResponseEntity<RespuestaSumaNumeros> resolver(@Valid @RequestBody SolicitudSumaNumeros solicitud) {
        int[] indices = servicio.ejecutar(solicitud.getNumeros(), solicitud.getDestino());
        return ResponseEntity.ok(new RespuestaSumaNumeros(indices[0], indices[1]));
    }
}
