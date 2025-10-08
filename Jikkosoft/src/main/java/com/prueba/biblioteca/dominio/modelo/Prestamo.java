package com.prueba.biblioteca.dominio.modelo;

import com.prueba.biblioteca.dominio.modelo.objetosvalor.LibroId;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.MiembroId;
import lombok.Builder;
import lombok.Value;
import java.time.LocalDate;
import java.util.Optional;

@Value
@Builder(toBuilder = true)
public class Prestamo {
    Long id;
    LibroId libroId;
    MiembroId miembroId;
    LocalDate fechaPrestamo;
    LocalDate fechaVencimiento;
    LocalDate fechaDevolucion;

    public boolean estaVencido() {
        return fechaDevolucion == null && LocalDate.now().isAfter(fechaVencimiento);
    }

    public Optional<LocalDate> obtenerFechaDevolucion() {
        return Optional.ofNullable(fechaDevolucion);
    }

    public Prestamo marcarComoDevuelto() {
        return this.toBuilder()
                .fechaDevolucion(LocalDate.now())
                .build();
    }

    public static Prestamo crear(LibroId libroId, MiembroId miembroId, int diasDuracionPrestamo) {
        LocalDate hoy = LocalDate.now();
        return Prestamo.builder()
                .libroId(libroId)
                .miembroId(miembroId)
                .fechaPrestamo(hoy)
                .fechaVencimiento(hoy.plusDays(diasDuracionPrestamo))
                .build();
    }
}