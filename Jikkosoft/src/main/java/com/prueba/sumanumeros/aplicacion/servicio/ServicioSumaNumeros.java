package com.prueba.sumanumeros.aplicacion.servicio;

import com.prueba.sumanumeros.dominio.puerto.entrada.CasoUsoSumaNumeros;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementa usando un mapa valor->índice.
 * Lanza IllegalArgumentException cuando no existe solución válida.
 */
@Service
public class ServicioSumaNumeros implements CasoUsoSumaNumeros {

    @Override
    public int[] ejecutar(List<Integer> numeros, int destino) {
        if (numeros == null || numeros.size() < 2) {
            throw new IllegalArgumentException("La lista debe tener al menos dos elementos.");
        }

        Map<Integer, Integer> indicePorValor = new HashMap<>();
        for (int i = 0; i < numeros.size(); i++) {
            int actual = numeros.get(i);
            int complemento = destino - actual;

            if (indicePorValor.containsKey(complemento)) {
                return new int[]{ indicePorValor.get(complemento), i };
            }
            indicePorValor.put(actual, i);
        }
        throw new IllegalArgumentException("No se encontraron dos números que sumen el destino.");
    }
}
