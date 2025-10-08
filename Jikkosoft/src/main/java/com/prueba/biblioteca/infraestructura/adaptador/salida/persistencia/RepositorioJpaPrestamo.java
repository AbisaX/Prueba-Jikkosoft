package com.prueba.biblioteca.infraestructura.adaptador.salida.persistencia;

import com.prueba.biblioteca.infraestructura.adaptador.salida.entidad.PrestamoEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RepositorioJpaPrestamo extends JpaRepository<PrestamoEntidad, Long> {
    List<PrestamoEntidad> findByMiembroId(UUID miembroId);
    List<PrestamoEntidad> findByFechaDevolucionIsNull();
    boolean existsByLibroIdAndFechaDevolucionIsNull(UUID libroId);
}