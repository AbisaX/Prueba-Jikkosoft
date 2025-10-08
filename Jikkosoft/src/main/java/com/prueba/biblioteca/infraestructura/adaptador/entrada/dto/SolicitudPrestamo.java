package com.prueba.biblioteca.infraestructura.adaptador.entrada.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudPrestamo {
    @NotBlank(message = "El ID del libro es requerido")
    private String libroId;

    @NotBlank(message = "El ID del miembro es requerido")
    private String miembroId;
}