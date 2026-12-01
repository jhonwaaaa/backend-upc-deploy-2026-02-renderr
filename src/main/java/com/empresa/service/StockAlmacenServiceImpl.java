package com.empresa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.empresa.entity.StockAlmacen;
import com.empresa.repository.StockAlmacenRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StockAlmacenServiceImpl implements StockAlmacenService {

    private final StockAlmacenRepository repository;

    @Override
    public List<StockAlmacen> listaStockAlmacen() {
        return repository.findAll();
    }

    @Override
    public StockAlmacen insertaActualizaStockAlmacen(StockAlmacen obj) {
        if (obj.getCantidad() == null) {
            obj.setCantidad(0);
        }
        if (obj.getStockMinimo() == null) {
            obj.setStockMinimo(0);
        }
        if (obj.getEstado() == null) {
            obj.setEstado("1");
        }
        return repository.save(obj);
    }

    @Override
    public Optional<StockAlmacen> buscaPorId(int id) {
        return repository.findById(id);
    }

    @Override
    public void eliminaStockAlmacen(int id) {
        repository.deleteById(id);
    }
}
