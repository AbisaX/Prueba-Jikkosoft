package com.prueba.biblioteca.dominio.modelo.objetosvalor;

import lombok.Value;
import java.util.UUID;

@Value(staticConstructor = "de")
public class LibroId {
    UUID valor;

    public static LibroId generar() {
        return LibroId.de(UUID.randomUUID());
    }
}