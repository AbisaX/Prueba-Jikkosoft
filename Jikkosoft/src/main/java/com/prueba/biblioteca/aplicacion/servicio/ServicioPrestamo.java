package com.prueba.biblioteca.aplicacion.servicio;

import com.prueba.biblioteca.dominio.excepcion.LibroNoDisponibleExcepcion;
import com.prueba.biblioteca.dominio.excepcion.LibroNoEncontradoExcepcion;
import com.prueba.biblioteca.dominio.excepcion.PrestamoNoEncontradoExcepcion;
import com.prueba.biblioteca.dominio.excepcion.MiembroNoEncontradoExcepcion;
import com.prueba.biblioteca.dominio.modelo.Prestamo;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.LibroId;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.MiembroId;
import com.prueba.biblioteca.dominio.puerto.entrada.CasoUsoPrestamo;
import com.prueba.biblioteca.dominio.puerto.salida.RepositorioLibro;
import com.prueba.biblioteca.dominio.puerto.salida.RepositorioPrestamo;
import com.prueba.biblioteca.dominio.puerto.salida.RepositorioMiembro;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ServicioPrestamo implements CasoUsoPrestamo {

    private static final int DURACION_PRESTAMO_DIAS = 14;

    private final RepositorioPrestamo repositorioPrestamo;
    private final RepositorioLibro repositorioLibro;
    private final RepositorioMiembro repositorioMiembro;

    @Override
    public Prestamo prestarLibro(LibroId libroId, MiembroId miembroId) {
        // Validar que el libro existe y está disponible
        var libro = repositorioLibro.buscarPorId(libroId)
                .orElseThrow(() -> new LibroNoEncontradoExcepcion(
                        "Libro no encontrado con id: " + libroId.getValor()));

        if (!libro.isDisponible()) {
            throw new LibroNoDisponibleExcepcion("El libro no está disponible para préstamo");
        }

        // Validar que el miembro existe y está activo
        var miembro = repositorioMiembro.buscarPorId(miembroId)
                .orElseThrow(() -> new MiembroNoEncontradoExcepcion(
                        "Miembro no encontrado con id: " + miembroId.getValor()));

        if (!miembro.isActivo()) {
            throw new IllegalStateException("El miembro no está activo");
        }

        // Crear préstamo
        Prestamo prestamo = Prestamo.crear(libroId, miembroId, DURACION_PRESTAMO_DIAS);
        Prestamo prestamoGuardado = repositorioPrestamo.guardar(prestamo);

        // Marcar libro como prestado
        repositorioLibro.guardar(libro.marcarComoPrestado());

        return prestamoGuardado;
    }

    @Override
    public Prestamo devolverLibro(Long prestamoId) {
        Prestamo prestamo = repositorioPrestamo.buscarPorId(prestamoId)
                .orElseThrow(() -> new PrestamoNoEncontradoExcepcion(
                        "Préstamo no encontrado con id: " + prestamoId));

        if (prestamo.obtenerFechaDevolucion().isPresent()) {
            throw new IllegalStateException("El libro ya fue devuelto");
        }

        // Marcar préstamo como devuelto
        Prestamo prestamoDevuelto = repositorioPrestamo.guardar(prestamo.marcarComoDevuelto());

        // Marcar libro como disponible
        repositorioLibro.buscarPorId(prestamo.getLibroId())
                .map(libro -> repositorioLibro.guardar(libro.marcarComoDevuelto()));

        return prestamoDevuelto;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Prestamo> buscarPorId(Long id) {
        return repositorioPrestamo.buscarPorId(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Prestamo> buscarPorMiembroId(MiembroId miembroId) {
        return repositorioPrestamo.buscarPorMiembroId(miembroId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Prestamo> buscarPrestamosActivos() {
        return repositorioPrestamo.buscarPorFechaDevolucionEsNulo();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Prestamo> buscarPrestamosVencidos() {
        return buscarPrestamosActivos().stream()
                .filter(Prestamo::estaVencido)
                .collect(Collectors.toList());
    }
}