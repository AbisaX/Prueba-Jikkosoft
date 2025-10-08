package com.prueba.biblioteca.aplicacion.servicio;

import com.prueba.biblioteca.dominio.excepcion.LibroNoEncontradoExcepcion;
import com.prueba.biblioteca.dominio.modelo.Libro;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.LibroId;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.ISBN;
import com.prueba.biblioteca.dominio.puerto.entrada.CasoUsoLibro;
import com.prueba.biblioteca.dominio.puerto.salida.RepositorioLibro;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ServicioLibro implements CasoUsoLibro {

    private final RepositorioLibro repositorioLibro;

    @Override
    public Libro crearLibro(ISBN isbn, String titulo, String autor, String fechaPublicacion) {
        LocalDate fechaPub = LocalDate.parse(fechaPublicacion);
        Libro libro = Libro.crear(isbn, titulo, autor, fechaPub)
                .toBuilder()
                .id(LibroId.generar())
                .build();
        return repositorioLibro.guardar(libro);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Libro> buscarPorId(LibroId id) {
        return repositorioLibro.buscarPorId(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Libro> buscarPorIsbn(ISBN isbn) {
        return repositorioLibro.buscarPorIsbn(isbn);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Libro> buscarTodos() {
        return repositorioLibro.buscarTodos();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Libro> buscarLibrosDisponibles() {
        return repositorioLibro.buscarPorDisponible(true);
    }

    @Override
    public Libro actualizarLibro(LibroId id, String titulo, String autor) {
        return repositorioLibro.buscarPorId(id)
                .map(libro -> libro.toBuilder()
                        .titulo(titulo)
                        .autor(autor)
                        .build())
                .map(repositorioLibro::guardar)
                .orElseThrow(() -> new LibroNoEncontradoExcepcion(
                        "Libro no encontrado con id: " + id.getValor()));
    }

    @Override
    public void eliminarLibro(LibroId id) {
        if (!repositorioLibro.existePorId(id)) {
            throw new LibroNoEncontradoExcepcion("Libro no encontrado con id: " + id.getValor());
        }
        repositorioLibro.eliminarPorId(id);
    }
}