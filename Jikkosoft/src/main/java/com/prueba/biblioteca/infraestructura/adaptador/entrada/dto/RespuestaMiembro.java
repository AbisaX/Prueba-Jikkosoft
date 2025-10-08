package com.prueba.biblioteca.infraestructura.adaptador.entrada.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RespuestaMiembro {
    private String id;
    private String nombre;
    private String correoElectronico;
    private String fechaRegistro;
    private boolean activo;
}