package com.biblioteca.dominio.puerto.salida;

import com.biblioteca.dominio.modelo.Prestamo;
import com.biblioteca.dominio.modelo.objetosvalor.LibroId;
import com.biblioteca.dominio.modelo.objetosvalor.MiembroId;
import java.util.List;
import java.util.Optional;

public interface RepositorioPrestamo {
    Prestamo guardar(Prestamo prestamo);
    Optional<Prestamo> buscarPorId(Long id);
    List<Prestamo> buscarPorMiembroId(MiembroId miembroId);
    List<Prestamo> buscarPorFechaDevolucionEsNulo();
    List<Prestamo> buscarTodos();
    boolean existenPrestamosActivosParaLibro(LibroId libroId);
}