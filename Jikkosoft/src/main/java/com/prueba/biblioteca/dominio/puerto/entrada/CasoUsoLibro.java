package com.prueba.biblioteca.dominio.puerto.entrada;

import com.prueba.biblioteca.dominio.modelo.Libro;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.LibroId;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.ISBN;
import java.util.List;
import java.util.Optional;

public interface CasoUsoLibro {
    Libro crearLibro(ISBN isbn, String titulo, String autor, String fechaPublicacion);
    Optional<Libro> buscarPorId(LibroId id);
    Optional<Libro> buscarPorIsbn(ISBN isbn);
    List<Libro> buscarTodos();
    List<Libro> buscarLibrosDisponibles();
    Libro actualizarLibro(LibroId id, String titulo, String autor);
    void eliminarLibro(LibroId id);
}
