package com.prueba.biblioteca.dominio.puerto.entrada;

import com.prueba.biblioteca.dominio.modelo.Miembro;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.MiembroId;
import com.prueba.biblioteca.dominio.modelo.objetosvalor.CorreoElectronico;
import java.util.List;
import java.util.Optional;

public interface CasoUsoMiembro {
    Miembro registrarMiembro(String nombre, CorreoElectronico correo);
    Optional<Miembro> buscarPorId(MiembroId id);
    Optional<Miembro> buscarPorCorreo(CorreoElectronico correo);
    List<Miembro> buscarTodos();
    List<Miembro> buscarMiembrosActivos();
    Miembro actualizarMiembro(MiembroId id, String nombre, CorreoElectronico correo);
    Miembro desactivarMiembro(MiembroId id);
    void eliminarMiembro(MiembroId id);
}