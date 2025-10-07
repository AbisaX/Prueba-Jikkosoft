package com.biblioteca.dominio.modelo.objetosvalor;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Value;
import java.util.regex.Pattern;

@Data
@AllArgsConstructor
public class CorreoElectronico {
    private static final Pattern PATRON_CORREO =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    String valor;

    public static CorreoElectronico de(String valor) {
        if (!esValido(valor)) {
            throw new IllegalArgumentException("Formato de correo electrónico inválido");
        }
        return new CorreoElectronico(valor);
    }

    private static boolean esValido(String correo) {
        return correo != null && PATRON_CORREO.matcher(correo).matches();
    }
}