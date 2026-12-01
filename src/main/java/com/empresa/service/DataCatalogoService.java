package com.empresa.service;

import java.util.List;
import java.util.Optional;

import com.empresa.entity.DataCatalogo;

public interface DataCatalogoService {
    List<DataCatalogo> listarTodos();
    Optional<DataCatalogo> obtenerPorId(Integer id);
    DataCatalogo registrar(DataCatalogo obj);
    DataCatalogo actualizar(DataCatalogo obj);
    void eliminar(Integer id);
    List<DataCatalogo> buscarPorDescripcion(String descripcion);
    
	public abstract List<DataCatalogo> listaDataCatalogo(int idTipo);
}
