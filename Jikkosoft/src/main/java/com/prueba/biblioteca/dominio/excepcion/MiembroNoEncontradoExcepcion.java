package com.prueba.biblioteca.dominio.excepcion;

public class MiembroNoEncontradoExcepcion extends RuntimeException {
    public MiembroNoEncontradoExcepcion(String mensaje) {
        super(mensaje);
    }
}