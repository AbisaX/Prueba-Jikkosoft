package com.prueba.biblioteca.infraestructura.adaptador.entrada.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RespuestaLibro {
    private String id;
    private String isbn;
    private String titulo;
    private String autor;
    private String fechaPublicacion;
    private boolean disponible;
}
