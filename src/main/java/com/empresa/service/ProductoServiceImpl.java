package com.empresa.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.empresa.entity.Producto;
import com.empresa.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repository;

    @Override
    public List<Producto> listaProducto() {
        return repository.findAll();
    }

    @Override
    public Producto insertaActualizaProducto(Producto obj) {
        if (obj.getPrecioUnitario() == null) {
            obj.setPrecioUnitario(BigDecimal.ZERO);
        }
        if (obj.getStockActual() == null) {
            obj.setStockActual(0);
        }
        if (obj.getEstado() == null) {
            obj.setEstado("1");
        }
        return repository.save(obj);
    }

    @Override
    public Optional<Producto> buscaPorId(int id) {
        return repository.findById(id);
    }

    @Override
    public void eliminaProducto(int id) {
        repository.deleteById(id);
    }
}
