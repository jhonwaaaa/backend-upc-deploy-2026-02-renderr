package com.empresa.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.empresa.entity.OrdenCompra;
import com.empresa.repository.OrdenCompraRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrdenCompraServiceImpl implements OrdenCompraService {

    private final OrdenCompraRepository repository;

    @Override
    public List<OrdenCompra> listaOrdenCompra() {
        return repository.findAll();
    }

    @Override
    public OrdenCompra insertaActualizaOrdenCompra(OrdenCompra obj) {
        if (obj.getFechaOrden() == null) {
            obj.setFechaOrden(LocalDateTime.now());
        }
        if (obj.getMontoTotal() == null) {
            obj.setMontoTotal(BigDecimal.ZERO);
        }
        if (obj.getEstado() == null) {
            obj.setEstado("1");
        }
        return repository.save(obj);
    }

    @Override
    public Optional<OrdenCompra> buscaPorId(int id) {
        return repository.findById(id);
    }

    @Override
    public void eliminaOrdenCompra(int id) {
        repository.deleteById(id);
    }
}
