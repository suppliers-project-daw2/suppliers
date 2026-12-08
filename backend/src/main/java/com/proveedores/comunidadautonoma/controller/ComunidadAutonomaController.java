package com.proveedores.comunidadautonoma.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.proveedores.comunidadautonoma.domain.model.ComunidadAutonoma;
import com.proveedores.comunidadautonoma.domain.service.ComunidadAutonomaService;

@RestController
@RequestMapping("/api/comunidad-autonoma")
public class ComunidadAutonomaController {

    private final ComunidadAutonomaService service;

    public ComunidadAutonomaController(ComunidadAutonomaService service) {
        this.service = service;
    }

    @GetMapping("/{codigo}")
    public ComunidadAutonoma getByCodigo(@PathVariable String codigo) {
        return service.getByCodigo(codigo);
    }

    @GetMapping
    public List<ComunidadAutonoma> findAll() {
        return service.findAll();
    }

    @PostMapping
    public ResponseEntity<ComunidadAutonoma> create(@RequestBody ComunidadAutonoma c) {
        ComunidadAutonoma created = service.create(c);
        return ResponseEntity
                .created(URI.create("/api/comunidadautonoma/" + created.getCodigo()))
                .body(created);
    }

    @PutMapping("/{codigo}")
    public ComunidadAutonoma update(@PathVariable String codigo, @RequestBody ComunidadAutonoma c) {
        return service.update(codigo, c);
    }

    @DeleteMapping("/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteByCodigo(@PathVariable String codigo) {
        service.deleteByCodigo(codigo);
    }
}