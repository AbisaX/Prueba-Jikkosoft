package com.biblioteca.dominio.excepcion;

public class PrestamoNoEncontradoExcepcion extends RuntimeException {
    public PrestamoNoEncontradoExcepcion(String mensaje) {
        super(mensaje);
    }
}