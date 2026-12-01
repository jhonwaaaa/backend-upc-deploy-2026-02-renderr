package com.empresa.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.entity.Proveedor;
import com.empresa.service.ProveedorService;

import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/url/proveedor")
@CrossOrigin(AppSettings.URL_CROSS_ORIGIN)
@RequiredArgsConstructor
public class ProveedorController {

    private final ProveedorService service;

    @GetMapping
    public ResponseEntity<List<Proveedor>> lista() {
        return ResponseEntity.ok(service.listaProveedor());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Proveedor> buscaPorId(@PathVariable int id) {
        return service.buscaPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Proveedor> registra(@RequestBody Proveedor obj) {
        return ResponseEntity.ok(service.insertaActualizaProveedor(obj));
    }

    @PutMapping
    public ResponseEntity<Proveedor> actualiza(@RequestBody Proveedor obj) {
        return ResponseEntity.ok(service.insertaActualizaProveedor(obj));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> elimina(@PathVariable int id) {
        service.eliminaProveedor(id);
        return ResponseEntity.ok().build();
    }
}
