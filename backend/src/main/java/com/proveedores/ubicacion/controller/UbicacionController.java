package com.proveedores.ubicacion.controller;

import com.proveedores.ubicacion.domain.model.Ubicacion;
import com.proveedores.ubicacion.domain.service.UbicacionService;
import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/ubicacion")
public class UbicacionController {

    private final UbicacionService service;

    public UbicacionController(UbicacionService service) {
        this.service = service;
    }

    @GetMapping("/{codigo}")
    public Ubicacion getByCodigo(@PathVariable String codigo) {
        return service.findByCodigo(codigo);
    }

    @GetMapping
    public List<Ubicacion> findAll() {
        return service.findAll();
    }

    @PostMapping
    public ResponseEntity<Ubicacion> create(@RequestBody Ubicacion c) {
        Ubicacion created = service.create(c);
        return ResponseEntity
                .created(URI.create("/api/ubicacion/" + created.getCodigo()))
                .body(created);
    }

    @PutMapping("/{codigo}")
    public Ubicacion update(@PathVariable String codigo, @RequestBody Ubicacion c) {
        return service.update(codigo, c);
    }

    @DeleteMapping("/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteByCodigo(@PathVariable String codigo) {
        service.deleteByCodigo(codigo);
    }
}