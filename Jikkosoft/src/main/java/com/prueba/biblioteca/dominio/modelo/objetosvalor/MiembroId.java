package com.prueba.biblioteca.dominio.modelo.objetosvalor;

import lombok.Value;
import java.util.UUID;

@Value(staticConstructor = "de")
public class MiembroId {
    UUID valor;

    public static MiembroId generar() {
        return MiembroId.de(UUID.randomUUID());
    }
}