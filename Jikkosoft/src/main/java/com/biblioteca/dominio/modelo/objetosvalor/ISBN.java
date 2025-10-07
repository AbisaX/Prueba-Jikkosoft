package com.biblioteca.dominio.modelo.objetosvalor;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Value;

@Data
@AllArgsConstructor
public class ISBN {
    String valor;

    public static ISBN de(String valor) {
        if (!esValido(valor)) {
            throw new IllegalArgumentException("Formato de ISBN inválido");
        }
        return new ISBN(valor);
    }

    private static boolean esValido(String isbn) {
        if (isbn == null) return false;
        String limpio = isbn.replaceAll("-", "");
        return limpio.matches("\\d{10}|\\d{13}");
    }
}