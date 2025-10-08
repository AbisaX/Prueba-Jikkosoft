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
public class SolicitudLibro {
    @NotBlank(message = "El ISBN es requerido")
    private String isbn;

    @NotBlank(message = "El título es requerido")
    private String titulo;

    @NotBlank(message = "El autor es requerido")
    private String autor;

    @NotBlank(message = "La fecha de publicación es requerida")
    private String fechaPublicacion;
}