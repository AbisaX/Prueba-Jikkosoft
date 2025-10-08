package com.prueba.sumanumeros.infraestructura.adaptador.entrada.dto;

/**
 * Respuesta con los dos índices encontrados.
 */
public class RespuestaSumaNumeros {
    private final int indice1;
    private final int indice2;

    public RespuestaSumaNumeros(int indice1, int indice2) {
        this.indice1 = indice1;
        this.indice2 = indice2;
    }

    public int getIndice1() { return indice1; }
    public int getIndice2() { return indice2; }
}
