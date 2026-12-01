
package com.empresa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.empresa.entity.Almacen;
import com.empresa.repository.AlmacenRepository;

import com.empresa.dto.AlmacenUbicacionDTO;
import com.empresa.dto.AlmacenTipoDTO;
import com.empresa.dto.AlmacenEstadoDTO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AlmacenServiceImpl implements AlmacenService {

    private final AlmacenRepository repository;

    // Listar almacenes
    @Override
    public List<Almacen> listaAlmacen() {
        return repository.findAll();
    }

    // Registrar o actualizar almacen
    @Override
    public Almacen insertaActualizaAlmacen(Almacen obj) {

        if (obj.getNombre() == null ||
                obj.getNombre().trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El nombre del almacen es obligatorio");
        }

        String nombre = obj.getNombre().trim();
        obj.setNombre(nombre);

        boolean existe;

        if (obj.getIdAlmacen() == null) {
            existe = repository.contarPorNombre(nombre) > 0;
        } else {
            existe = repository.contarPorNombreEnOtroAlmacen(
                    nombre, obj.getIdAlmacen()) > 0;
        }

        if (existe) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ya existe un almacen registrado con ese nombre");
        }

        if (obj.getEstado() == null) {
            obj.setEstado("1");
        }

        return repository.save(obj);
    }

    // Buscar por ID
    @Override
    public Optional<Almacen> buscaPorId(int id) {
        return repository.findById(id);
    }

    // Eliminar almacen
    @Override
    public void eliminaAlmacen(int id) {
        repository.deleteById(id);
    }

    // Consulta dinamica por dos campos
    @Override
    public List<Almacen> consultaDinamica(
            String nombre, int tipo) {
        return repository.consultaDinamica(nombre, tipo);
    }

    // Cantidad por ubicacion
    @Override
    public List<AlmacenUbicacionDTO> cantidadPorUbicacion() {
        return repository.cantidadPorUbicacion();
    }

    // Cantidad por tipo
    @Override
    public List<AlmacenTipoDTO> cantidadPorTipo() {
        return repository.cantidadPorTipo();
    }

    // Cantidad por estado
    @Override
    public List<AlmacenEstadoDTO> cantidadPorEstado() {
        return repository.cantidadPorEstado();
    }
}
