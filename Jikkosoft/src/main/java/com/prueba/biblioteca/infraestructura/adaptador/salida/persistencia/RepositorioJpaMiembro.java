package com.prueba.biblioteca.infraestructura.adaptador.salida.persistencia;

import com.prueba.biblioteca.infraestructura.adaptador.salida.entidad.MiembroEntidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RepositorioJpaMiembro extends JpaRepository<MiembroEntidad, UUID> {
    Optional<MiembroEntidad> findByCorreoElectronico(String correoElectronico);
    List<MiembroEntidad> findByActivo(boolean activo);
}
