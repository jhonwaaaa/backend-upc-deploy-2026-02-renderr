package com.empresa.service;

import java.util.List;
import java.util.Optional;

import com.empresa.entity.Producto;

public interface ProductoService {
    List<Producto> listaProducto();
    Producto insertaActualizaProducto(Producto obj);
    Optional<Producto> buscaPorId(int id);
    void eliminaProducto(int id);
}
