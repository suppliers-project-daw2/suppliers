package com.proveedores.ubicacion.internal.controller;

import com.proveedores.ubicacion.internal.domain.model.ComunidadAutonoma;
import com.proveedores.ubicacion.internal.usecase.dto.ComunidadAutonomaSummary;
import com.proveedores.ubicacion.internal.application.UbicacionModuleInt;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/internal/comunidad-autonoma")
public class ComunidadAutonomaHttpApi {

    private final UbicacionModuleInt service;

    public ComunidadAutonomaHttpApi(UbicacionModuleInt service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ComunidadAutonomaSummary>> listar() {
        return ResponseEntity.ok().body(
            service.listarTodasComunidades().stream()
                .map(c -> new ComunidadAutonomaSummary(c.getCodigo(), c.getNombre()))
                .toList()
        );
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<ComunidadAutonomaSummary> obtener(@PathVariable String codigo) {
        ComunidadAutonoma c = service.obtenerComunidad(codigo);
        return ResponseEntity.ok().body(
            new ComunidadAutonomaSummary(c.getCodigo(), c.getNombre())
        );
    }

    @PostMapping
    public ResponseEntity<ComunidadAutonomaSummary> crear(@RequestBody ComunidadAutonoma c) {
        ComunidadAutonoma creado = service.crearComunidad(c);
        return ResponseEntity.ok().body(
            new ComunidadAutonomaSummary(creado.getCodigo(), creado.getNombre())
        );
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<ComunidadAutonomaSummary> actualizar(@PathVariable String codigo, @RequestBody ComunidadAutonoma c) {
        ComunidadAutonoma actualizado = service.actualizarComunidad(codigo, c);
        return ResponseEntity.ok().body(
            new ComunidadAutonomaSummary(actualizado.getCodigo(), actualizado.getNombre())
        );
    }

    @DeleteMapping("/{codigo}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String codigo) {
        service.eliminarComunidad(codigo);
    }
}