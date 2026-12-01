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

import com.empresa.entity.OrdenCompra;
import com.empresa.service.OrdenCompraService;

import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/url/ordenCompra")
@CrossOrigin(AppSettings.URL_CROSS_ORIGIN)
@RequiredArgsConstructor
public class OrdenCompraController {

    private final OrdenCompraService service;

    @GetMapping
    public ResponseEntity<List<OrdenCompra>> lista() {
        return ResponseEntity.ok(service.listaOrdenCompra());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrdenCompra> buscaPorId(@PathVariable int id) {
        return service.buscaPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<OrdenCompra> registra(@RequestBody OrdenCompra obj) {
        return ResponseEntity.ok(service.insertaActualizaOrdenCompra(obj));
    }

    @PutMapping
    public ResponseEntity<OrdenCompra> actualiza(@RequestBody OrdenCompra obj) {
        return ResponseEntity.ok(service.insertaActualizaOrdenCompra(obj));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> elimina(@PathVariable int id) {
        service.eliminaOrdenCompra(id);
        return ResponseEntity.ok().build();
    }
}
