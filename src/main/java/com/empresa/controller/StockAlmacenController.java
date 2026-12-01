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

import com.empresa.entity.StockAlmacen;
import com.empresa.service.StockAlmacenService;

import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/url/stockAlmacen")
@CrossOrigin(AppSettings.URL_CROSS_ORIGIN)
@RequiredArgsConstructor
public class StockAlmacenController {

    private final StockAlmacenService service;

    @GetMapping
    public ResponseEntity<List<StockAlmacen>> lista() {
        return ResponseEntity.ok(service.listaStockAlmacen());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockAlmacen> buscaPorId(@PathVariable int id) {
        return service.buscaPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<StockAlmacen> registra(@RequestBody StockAlmacen obj) {
        return ResponseEntity.ok(service.insertaActualizaStockAlmacen(obj));
    }

    @PutMapping
    public ResponseEntity<StockAlmacen> actualiza(@RequestBody StockAlmacen obj) {
        return ResponseEntity.ok(service.insertaActualizaStockAlmacen(obj));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> elimina(@PathVariable int id) {
        service.eliminaStockAlmacen(id);
        return ResponseEntity.ok().build();
    }
}
