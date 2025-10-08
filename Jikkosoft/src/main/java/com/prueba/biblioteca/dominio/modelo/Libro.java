package com.prueba.biblioteca.dominio.modelo;

import com.prueba.biblioteca.dominio.modelo.objetosvalor.LibroId;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.ISBN;
import lombok.Builder;
import lombok.Value;
import java.time.LocalDate;

@Value
@Builder(toBuilder = true)
public class Libro {
    LibroId id;
    ISBN isbn;
    String titulo;
    String autor;
    LocalDate fechaPublicacion;
    boolean disponible;

    public Libro marcarComoPrestado() {
        return this.toBuilder()
                .disponible(false)
                .build();
    }

    public Libro marcarComoDevuelto() {
        return this.toBuilder()
                .disponible(true)
                .build();
    }

    public static Libro crear(ISBN isbn, String titulo, String autor, LocalDate fechaPublicacion) {
        return Libro.builder()
                .isbn(isbn)
                .titulo(titulo)
                .autor(autor)
                .fechaPublicacion(fechaPublicacion)
                .disponible(true)
                .build();
    }
}