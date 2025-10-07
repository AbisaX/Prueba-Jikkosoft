package com.biblioteca.dominio.puerto.salida;

import com.biblioteca.dominio.modelo.Miembro;
import com.biblioteca.dominio.modelo.objetosvalor.MiembroId;
import com.biblioteca.dominio.modelo.objetosvalor.CorreoElectronico;
import java.util.List;
import java.util.Optional;

public interface RepositorioMiembro {
    Miembro guardar(Miembro miembro);
    Optional<Miembro> buscarPorId(MiembroId id);
    Optional<Miembro> buscarPorCorreo(CorreoElectronico correo);
    List<Miembro> buscarTodos();
    List<Miembro> buscarPorActivo(boolean activo);
    void eliminarPorId(MiembroId id);
    boolean existePorId(MiembroId id);
}
