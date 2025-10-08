package com.prueba.biblioteca.infraestructura.adaptador.salida.persistencia;

import com.prueba.biblioteca.dominio.modelo.Miembro;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.CorreoElectronico;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.MiembroId;
import com.prueba.biblioteca.dominio.puerto.salida.RepositorioMiembro;
import com.prueba.biblioteca.infraestructura.adaptador.salida.entidad.MiembroEntidad;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class AdaptadorPersistenciaMiembro implements RepositorioMiembro {

    private final RepositorioJpaMiembro repositorioJpaMiembro;

    @Override
    public Miembro guardar(Miembro miembro) {
        MiembroEntidad entidad = aDominio(miembro);
        MiembroEntidad guardado = repositorioJpaMiembro.save(entidad);
        return aEntidad(guardado);
    }

    @Override
    public Optional<Miembro> buscarPorId(MiembroId id) {
        return repositorioJpaMiembro.findById(id.getValor())
                .map(this::aEntidad);
    }

    @Override
    public Optional<Miembro> buscarPorCorreo(CorreoElectronico correo) {
        return repositorioJpaMiembro.findByCorreoElectronico(correo.getValor())
                .map(this::aEntidad);
    }

    @Override
    public List<Miembro> buscarTodos() {
        return repositorioJpaMiembro.findAll().stream()
                .map(this::aEntidad)
                .collect(Collectors.toList());
    }

    @Override
    public List<Miembro> buscarPorActivo(boolean activo) {
        return repositorioJpaMiembro.findByActivo(activo).stream()
                .map(this::aEntidad)
                .collect(Collectors.toList());
    }

    @Override
    public void eliminarPorId(MiembroId id) {
        repositorioJpaMiembro.deleteById(id.getValor());
    }

    @Override
    public boolean existePorId(MiembroId id) {
        return repositorioJpaMiembro.existsById(id.getValor());
    }

    private Miembro aEntidad(MiembroEntidad entidad) {
        return Miembro.builder()
                .id(MiembroId.de(entidad.getId()))
                .nombre(entidad.getNombre())
                .correoElectronico(CorreoElectronico.de(entidad.getCorreoElectronico()))
                .fechaRegistro(entidad.getFechaRegistro())
                .activo(entidad.isActivo())
                .build();
    }

    private MiembroEntidad aDominio(Miembro miembro) {
        return MiembroEntidad.builder()
                .id(miembro.getId() != null ? miembro.getId().getValor() : null)
                .nombre(miembro.getNombre())
                .correoElectronico(miembro.getCorreoElectronico().getValor())
                .fechaRegistro(miembro.getFechaRegistro())
                .activo(miembro.isActivo())
                .build();
    }
}