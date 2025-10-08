package com.prueba.biblioteca.aplicacion.servicio;

import com.prueba.biblioteca.dominio.excepcion.MiembroNoEncontradoExcepcion;
import com.prueba.biblioteca.dominio.modelo.Miembro;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.CorreoElectronico;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.MiembroId;
import com.prueba.biblioteca.dominio.puerto.entrada.CasoUsoMiembro;
import com.prueba.biblioteca.dominio.puerto.salida.RepositorioMiembro;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ServicioMiembro implements CasoUsoMiembro {

    private final RepositorioMiembro repositorioMiembro;

    @Override
    public Miembro registrarMiembro(String nombre, CorreoElectronico correo) {
        Miembro miembro = Miembro.crear(nombre, correo)
                .toBuilder()
                .id(MiembroId.generar())
                .build();
        return repositorioMiembro.guardar(miembro);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Miembro> buscarPorId(MiembroId id) {
        return repositorioMiembro.buscarPorId(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Miembro> buscarPorCorreo(CorreoElectronico correo) {
        return repositorioMiembro.buscarPorCorreo(correo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Miembro> buscarTodos() {
        return repositorioMiembro.buscarTodos();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Miembro> buscarMiembrosActivos() {
        return repositorioMiembro.buscarPorActivo(true);
    }

    @Override
    public Miembro actualizarMiembro(MiembroId id, String nombre, CorreoElectronico correo) {
        return repositorioMiembro.buscarPorId(id)
                .map(miembro -> miembro.toBuilder()
                        .nombre(nombre)
                        .correoElectronico(correo)
                        .build())
                .map(repositorioMiembro::guardar)
                .orElseThrow(() -> new MiembroNoEncontradoExcepcion(
                        "Miembro no encontrado con id: " + id.getValor()));
    }

    @Override
    public Miembro desactivarMiembro(MiembroId id) {
        return repositorioMiembro.buscarPorId(id)
                .map(Miembro::desactivar)
                .map(repositorioMiembro::guardar)
                .orElseThrow(() -> new MiembroNoEncontradoExcepcion(
                        "Miembro no encontrado con id: " + id.getValor()));
    }

    @Override
    public void eliminarMiembro(MiembroId id) {
        if (!repositorioMiembro.existePorId(id)) {
            throw new MiembroNoEncontradoExcepcion(
                    "Miembro no encontrado con id: " + id.getValor());
        }
        repositorioMiembro.eliminarPorId(id);
    }
}

