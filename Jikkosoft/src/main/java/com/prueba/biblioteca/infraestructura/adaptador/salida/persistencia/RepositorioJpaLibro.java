package com.prueba.biblioteca.infraestructura.adaptador.salida.persistencia;

import com.prueba.biblioteca.infraestructura.adaptador.salida.entidad.LibroEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RepositorioJpaLibro extends JpaRepository<LibroEntidad, UUID> {
    Optional<LibroEntidad> findByIsbn(String isbn);
    List<LibroEntidad> findByDisponible(boolean disponible);
}
