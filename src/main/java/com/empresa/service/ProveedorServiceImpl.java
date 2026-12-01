package com.empresa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.empresa.entity.Proveedor;
import com.empresa.repository.ProveedorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository repository;

    @Override
    public List<Proveedor> listaProveedor() {
        return repository.findAll();
    }

    @Override
    public Proveedor insertaActualizaProveedor(Proveedor obj) {
        if (obj.getEstado() == null) {
            obj.setEstado("1");
        }
        return repository.save(obj);
    }

    @Override
    public Optional<Proveedor> buscaPorId(int id) {
        return repository.findById(id);
    }

    @Override
    public void eliminaProveedor(int id) {
        repository.deleteById(id);
    }
}
