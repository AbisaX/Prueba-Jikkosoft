package com.prueba.biblioteca.dominio.puerto.salida;

import com.prueba.biblioteca.dominio.modelo.Libro;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.LibroId;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.ISBN;
import java.util.List;
import java.util.Optional;

public interface RepositorioLibro {
    Libro guardar(Libro libro);
    Optional<Libro> buscarPorId(LibroId id);
    Optional<Libro> buscarPorIsbn(ISBN isbn);
    List<Libro> buscarTodos();
    List<Libro> buscarPorDisponible(boolean disponible);
    void eliminarPorId(LibroId id);
    boolean existePorId(LibroId id);
}