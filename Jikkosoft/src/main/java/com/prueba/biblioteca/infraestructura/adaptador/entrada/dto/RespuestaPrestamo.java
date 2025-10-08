package com.prueba.biblioteca.infraestructura.adaptador.entrada.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RespuestaPrestamo {
    private Long id;
    private String libroId;
    private String miembroId;
    private String fechaPrestamo;
    private String fechaVencimiento;
    private String fechaDevolucion;
    private boolean vencido;
}