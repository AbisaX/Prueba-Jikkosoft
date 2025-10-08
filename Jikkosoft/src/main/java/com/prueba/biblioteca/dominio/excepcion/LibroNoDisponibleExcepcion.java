package com.prueba.biblioteca.dominio.excepcion;

public class LibroNoDisponibleExcepcion extends RuntimeException {
    public LibroNoDisponibleExcepcion(String mensaje) {
        super(mensaje);
    }
}