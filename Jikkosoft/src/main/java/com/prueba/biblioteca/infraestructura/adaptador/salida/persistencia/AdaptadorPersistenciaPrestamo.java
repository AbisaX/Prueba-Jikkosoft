package com.prueba.biblioteca.infraestructura.adaptador.salida.persistencia;

import com.prueba.biblioteca.dominio.modelo.Prestamo;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.LibroId;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.MiembroId;
import com.prueba.biblioteca.dominio.puerto.salida.RepositorioPrestamo;
import com.prueba.biblioteca.infraestructura.adaptador.salida.entidad.PrestamoEntidad;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class AdaptadorPersistenciaPrestamo implements RepositorioPrestamo {

    private final RepositorioJpaPrestamo repositorioJpaPrestamo;

    @Override
    public Prestamo guardar(Prestamo prestamo) {
        PrestamoEntidad entidad = aDominio(prestamo);
        PrestamoEntidad guardado = repositorioJpaPrestamo.save(entidad);
        return aEntidad(guardado);
    }

    @Override
    public Optional<Prestamo> buscarPorId(Long id) {
        return repositorioJpaPrestamo.findById(id)
                .map(this::aEntidad);
    }

    @Override
    public List<Prestamo> buscarPorMiembroId(MiembroId miembroId) {
        return repositorioJpaPrestamo.findByMiembroId(miembroId.getValor()).stream()
                .map(this::aEntidad)
                .collect(Collectors.toList());
    }

    @Override
    public List<Prestamo> buscarPorFechaDevolucionEsNulo() {
        return repositorioJpaPrestamo.findByFechaDevolucionIsNull().stream()
                .map(this::aEntidad)
                .collect(Collectors.toList());
    }

    @Override
    public List<Prestamo> buscarTodos() {
        return repositorioJpaPrestamo.findAll().stream()
                .map(this::aEntidad)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existenPrestamosActivosParaLibro(LibroId libroId) {
        return repositorioJpaPrestamo.existsByLibroIdAndFechaDevolucionIsNull(libroId.getValor());
    }

    private Prestamo aEntidad(PrestamoEntidad entidad) {
        return Prestamo.builder()
                .id(entidad.getId())
                .libroId(LibroId.de(entidad.getLibroId()))
                .miembroId(MiembroId.de(entidad.getMiembroId()))
                .fechaPrestamo(entidad.getFechaPrestamo())
                .fechaVencimiento(entidad.getFechaVencimiento())
                .fechaDevolucion(entidad.getFechaDevolucion())
                .build();
    }

    private PrestamoEntidad aDominio(Prestamo prestamo) {
        return PrestamoEntidad.builder()
                .id(prestamo.getId())
                .libroId(prestamo.getLibroId().getValor())
                .miembroId(prestamo.getMiembroId().getValor())
                .fechaPrestamo(prestamo.getFechaPrestamo())
                .fechaVencimiento(prestamo.getFechaVencimiento())
                .fechaDevolucion(prestamo.obtenerFechaDevolucion().orElse(null))
                .build();
    }
}