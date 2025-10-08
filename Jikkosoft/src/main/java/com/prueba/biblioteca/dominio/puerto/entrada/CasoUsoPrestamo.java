package com.prueba.biblioteca.dominio.puerto.entrada;

import com.prueba.biblioteca.dominio.modelo.Prestamo;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.LibroId;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.MiembroId;
import java.util.List;
import java.util.Optional;

public interface CasoUsoPrestamo {
    Prestamo prestarLibro(LibroId libroId, MiembroId miembroId);
    Prestamo devolverLibro(Long prestamoId);
    Optional<Prestamo> buscarPorId(Long id);
    List<Prestamo> buscarPorMiembroId(MiembroId miembroId);
    List<Prestamo> buscarPrestamosActivos();
    List<Prestamo> buscarPrestamosVencidos();
}