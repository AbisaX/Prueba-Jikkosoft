package com.prueba.biblioteca.dominio.excepcion;

public class LibroNoEncontradoExcepcion extends RuntimeException {
    public LibroNoEncontradoExcepcion(String mensaje) {
        super(mensaje);
    }
}