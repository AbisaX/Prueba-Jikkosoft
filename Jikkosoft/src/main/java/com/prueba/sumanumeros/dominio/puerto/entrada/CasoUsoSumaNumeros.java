package com.prueba.sumanumeros.dominio.puerto.entrada;

import java.util.List;

/**
 * Define el contrato del caso de uso para hallar los índices
 * de dos números que suman el destino.
 */
public interface CasoUsoSumaNumeros {
    int[] ejecutar(List<Integer> numeros, int destino);
}
