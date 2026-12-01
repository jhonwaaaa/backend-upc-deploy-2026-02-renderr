
package com.empresa.service;

import java.util.List;
import java.util.Optional;

import com.empresa.entity.Almacen;
import com.empresa.dto.AlmacenUbicacionDTO;
import com.empresa.dto.AlmacenTipoDTO;
import com.empresa.dto.AlmacenEstadoDTO;

public interface AlmacenService {

    // Metodos originales
    List<Almacen> listaAlmacen();

    Almacen insertaActualizaAlmacen(Almacen obj);

    Optional<Almacen> buscaPorId(int id);

    void eliminaAlmacen(int id);

    // Consulta por dos campos
    List<Almacen> consultaDinamica(
            String nombre, int tipo);

    // Reportes graficos
    List<AlmacenUbicacionDTO> cantidadPorUbicacion();

    List<AlmacenTipoDTO> cantidadPorTipo();

    List<AlmacenEstadoDTO> cantidadPorEstado();

}
