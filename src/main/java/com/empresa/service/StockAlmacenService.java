package com.empresa.service;

import java.util.List;
import java.util.Optional;

import com.empresa.entity.StockAlmacen;

public interface StockAlmacenService {
    List<StockAlmacen> listaStockAlmacen();
    StockAlmacen insertaActualizaStockAlmacen(StockAlmacen obj);
    Optional<StockAlmacen> buscaPorId(int id);
    void eliminaStockAlmacen(int id);
}
