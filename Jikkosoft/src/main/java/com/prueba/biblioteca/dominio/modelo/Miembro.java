package com.prueba.biblioteca.dominio.modelo;

import com.prueba.biblioteca.dominio.modelo.objetosvalor.CorreoElectronico;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.MiembroId;
import lombok.Builder;
import lombok.Value;
import java.time.LocalDate;

@Value
@Builder(toBuilder = true)
public class Miembro {
    MiembroId id;
    String nombre;
    CorreoElectronico correoElectronico;
    LocalDate fechaRegistro;
    boolean activo;

    public Miembro desactivar() {
        return this.toBuilder()
                .activo(false)
                .build();
    }

    public Miembro activar() {
        return this.toBuilder()
                .activo(true)
                .build();
    }

    public static Miembro crear(String nombre, CorreoElectronico correoElectronico) {
        return Miembro.builder()
                .nombre(nombre)
                .correoElectronico(correoElectronico)
                .fechaRegistro(LocalDate.now())
                .activo(true)
                .build();
    }
}