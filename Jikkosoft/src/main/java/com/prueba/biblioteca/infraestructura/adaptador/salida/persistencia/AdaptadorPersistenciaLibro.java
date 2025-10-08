package com.prueba.biblioteca.infraestructura.adaptador.salida.persistencia;

import com.prueba.biblioteca.dominio.modelo.Libro;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.LibroId;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.ISBN;
import com.prueba.biblioteca.dominio.puerto.salida.RepositorioLibro;
import com.prueba.biblioteca.infraestructura.adaptador.salida.entidad.LibroEntidad;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class AdaptadorPersistenciaLibro implements RepositorioLibro {

    private final RepositorioJpaLibro repositorioJpaLibro;

    @Override
    public Libro guardar(Libro libro) {
        LibroEntidad entidad = aDominio(libro);
        LibroEntidad guardado = repositorioJpaLibro.save(entidad);
        return aEntidad(guardado);
    }

    @Override
    public Optional<Libro> buscarPorId(LibroId id) {
        return repositorioJpaLibro.findById(id.getValor())
                .map(this::aEntidad);
    }

    @Override
    public Optional<Libro> buscarPorIsbn(ISBN isbn) {
        return repositorioJpaLibro.findByIsbn(isbn.getValor())
                .map(this::aEntidad);
    }

    @Override
    public List<Libro> buscarTodos() {
        return repositorioJpaLibro.findAll().stream()
                .map(this::aEntidad)
                .collect(Collectors.toList());
    }

    @Override
    public List<Libro> buscarPorDisponible(boolean disponible) {
        return repositorioJpaLibro.findByDisponible(disponible).stream()
                .map(this::aEntidad)
                .collect(Collectors.toList());
    }

    @Override
    public void eliminarPorId(LibroId id) {
        repositorioJpaLibro.deleteById(id.getValor());
    }

    @Override
    public boolean existePorId(LibroId id) {
        return repositorioJpaLibro.existsById(id.getValor());
    }

    private Libro aEntidad(LibroEntidad entidad) {
        return Libro.builder()
                .id(LibroId.de(entidad.getId()))
                .isbn(ISBN.de(entidad.getIsbn()))
                .titulo(entidad.getTitulo())
                .autor(entidad.getAutor())
                .fechaPublicacion(entidad.getFechaPublicacion())
                .disponible(entidad.isDisponible())
                .build();
    }

    private LibroEntidad aDominio(Libro libro) {
        return LibroEntidad.builder()
                .id(libro.getId() != null ? libro.getId().getValor() : null)
                .isbn(libro.getIsbn().getValor())
                .titulo(libro.getTitulo())
                .autor(libro.getAutor())
                .fechaPublicacion(libro.getFechaPublicacion())
                .disponible(libro.isDisponible())
                .build();
    }
}