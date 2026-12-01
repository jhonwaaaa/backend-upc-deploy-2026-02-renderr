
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.entity.Almacen;
import com.empresa.service.AlmacenService;

import com.empresa.dto.AlmacenUbicacionDTO;
import com.empresa.dto.AlmacenTipoDTO;
import com.empresa.dto.AlmacenEstadoDTO;

import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/url/almacen")
@CrossOrigin(AppSettings.URL_CROSS_ORIGIN)
@RequiredArgsConstructor
public class AlmacenController {

    private final AlmacenService service;

    // Listar almacenes
    @GetMapping
    public ResponseEntity<List<Almacen>> lista() {
        return ResponseEntity.ok(service.listaAlmacen());
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Almacen> buscaPorId(@PathVariable int id) {
        return service.buscaPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Registrar almacen
    @PostMapping
    public ResponseEntity<Almacen> registra(@RequestBody Almacen obj) {
        return ResponseEntity.ok(
                service.insertaActualizaAlmacen(obj));
    }

    // Actualizar almacen
    @PutMapping
    public ResponseEntity<Almacen> actualiza(@RequestBody Almacen obj) {
        return ResponseEntity.ok(
                service.insertaActualizaAlmacen(obj));
    }

    // Eliminar almacen
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> elimina(@PathVariable int id) {
        service.eliminaAlmacen(id);
        return ResponseEntity.ok().build();
    }

    // CONSULTA POR DOS CAMPOS
    @GetMapping("/consultaDinamica")
    public ResponseEntity<List<Almacen>> consultaDinamica(

            @RequestParam(
                name = "nombre",
                required = false,
                defaultValue = ""
            ) String vnombre,

            @RequestParam(
                name = "tipo",
                required = false,
                defaultValue = "-1"
            ) int vtipo) {

        List<Almacen> lista = service.consultaDinamica(
                "%" + vnombre.toLowerCase() + "%",
                vtipo
        );

        return ResponseEntity.ok(lista);
    }

    // REPORTE POR UBICACION
    @GetMapping("/grafico/ubicacion")
    public ResponseEntity<List<AlmacenUbicacionDTO>>
            cantidadPorUbicacion() {

        return ResponseEntity.ok(
                service.cantidadPorUbicacion());
    }

    // REPORTE POR TIPO
    @GetMapping("/grafico/tipo")
    public ResponseEntity<List<AlmacenTipoDTO>>
            cantidadPorTipo() {

        return ResponseEntity.ok(
                service.cantidadPorTipo());
    }

    // REPORTE POR ESTADO
    @GetMapping("/grafico/estado")
    public ResponseEntity<List<AlmacenEstadoDTO>>
            cantidadPorEstado() {

        return ResponseEntity.ok(
                service.cantidadPorEstado());
    }

}
