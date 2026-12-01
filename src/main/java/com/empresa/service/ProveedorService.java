package com.empresa.service;

import java.util.List;
import java.util.Optional;

import com.empresa.entity.Proveedor;

public interface ProveedorService {
    List<Proveedor> listaProveedor();
    Proveedor insertaActualizaProveedor(Proveedor obj);
    Optional<Proveedor> buscaPorId(int id);
    void eliminaProveedor(int id);
}
