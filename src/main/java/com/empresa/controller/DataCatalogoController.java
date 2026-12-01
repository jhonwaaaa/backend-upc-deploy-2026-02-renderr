package com.empresa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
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

import com.empresa.entity.DataCatalogo;
import com.empresa.service.DataCatalogoService;

import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/dataCatalogo")
@CrossOrigin(AppSettings.URL_CROSS_ORIGIN)
public class DataCatalogoController {

    private final DataCatalogoService service;

    @GetMapping
    public ResponseEntity<List<DataCatalogo>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DataCatalogo> obtenerPorId(@PathVariable Integer id) {
        return service.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<DataCatalogo> registrar(@RequestBody DataCatalogo obj) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrar(obj));
    }

    @PutMapping
    public ResponseEntity<DataCatalogo> actualizar(@RequestBody DataCatalogo obj) {
        return ResponseEntity.ok(service.actualizar(obj));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/descripcion/{descripcion}")
    public ResponseEntity<List<DataCatalogo>> buscarPorDescripcion(@PathVariable String descripcion) {
        return ResponseEntity.ok(service.buscarPorDescripcion(descripcion));
    }
}
