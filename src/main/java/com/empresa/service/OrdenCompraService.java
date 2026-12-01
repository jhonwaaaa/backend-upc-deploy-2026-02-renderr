package com.empresa.service;

import java.util.List;
import java.util.Optional;

import com.empresa.entity.OrdenCompra;

public interface OrdenCompraService {
    List<OrdenCompra> listaOrdenCompra();
    OrdenCompra insertaActualizaOrdenCompra(OrdenCompra obj);
    Optional<OrdenCompra> buscaPorId(int id);
    void eliminaOrdenCompra(int id);
}
