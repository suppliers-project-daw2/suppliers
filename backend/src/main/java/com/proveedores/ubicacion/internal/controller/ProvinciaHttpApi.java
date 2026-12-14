package com.proveedores.ubicacion.internal.controller;

import com.proveedores.ubicacion.internal.domain.model.Provincia;
import com.proveedores.ubicacion.internal.usecase.dto.ProvinciaSummary;
import com.proveedores.ubicacion.internal.application.UbicacionModuleInt;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/internal/provincia")
public class ProvinciaHttpApi {

    private final UbicacionModuleInt service;

    public ProvinciaHttpApi(UbicacionModuleInt service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ProvinciaSummary>> listar() {
        return ResponseEntity.ok().body(
            service.listarTodasProvincias().stream()
                .map(p -> new ProvinciaSummary(p.getCodigo(), p.getNombre(), p.getComunidadAutonomaCodigo()))
                .toList()
        );
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<ProvinciaSummary> obtener(@PathVariable String codigo) {
        Provincia p = service.obtenerProvincia(codigo);
        return ResponseEntity.ok().body(
            new ProvinciaSummary(p.getCodigo(), p.getNombre(), p.getComunidadAutonomaCodigo())
        );
    }

    @PostMapping
    public ResponseEntity<ProvinciaSummary> crear(@RequestBody Provincia p) {
        Provincia creado = service.crearProvincia(p);
        return ResponseEntity.ok().body(
            new ProvinciaSummary(creado.getCodigo(), creado.getNombre(), creado.getComunidadAutonomaCodigo())
        );
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<ProvinciaSummary> actualizar(@PathVariable String codigo, @RequestBody Provincia p) {
        Provincia actualizado = service.actualizarProvincia(codigo, p);
        return ResponseEntity.ok().body(
            new ProvinciaSummary(actualizado.getCodigo(), actualizado.getNombre(), actualizado.getComunidadAutonomaCodigo())
        );
    }

    @DeleteMapping("/{codigo}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String codigo) {
        service.eliminarProvincia(codigo);
    }
}