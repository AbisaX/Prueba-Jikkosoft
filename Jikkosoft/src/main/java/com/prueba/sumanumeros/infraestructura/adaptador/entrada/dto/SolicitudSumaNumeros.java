package com.prueba.sumanumeros.infraestructura.adaptador.entrada.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

/**
 * petición
 * 'numeros' debe tener al menos dos elementos.
 */
public class SolicitudSumaNumeros {

    @NotNull
    @Size(min = 2, message = "La lista 'numeros' debe tener al menos dos elementos.")
    private List<Integer> numeros;

    @NotNull
    private Integer destino;

    public List<Integer> getNumeros() { return numeros; }
    public void setNumeros(List<Integer> numeros) { this.numeros = numeros; }

    public Integer getDestino() { return destino; }
    public void setDestino(Integer destino) { this.destino = destino; }
}
