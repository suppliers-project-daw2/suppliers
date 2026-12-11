package com.proveedores.provincia.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proveedores.provincia.domain.model.Provincia;
import com.proveedores.provincia.domain.service.ProvinciaService;

@RestController
@RequestMapping("/api/provincia")

public class ProvinciaController {

    private final ProvinciaService service;

    public ProvinciaController(ProvinciaService service) {
        this.service = service;
    }

    @GetMapping("/{codigo}")
    public Provincia getByCodigo(@PathVariable String codigo) {
        return service.getByCodigo(codigo);
    }

    @GetMapping
    public List<Provincia> findAll() {
        return service.findAll();
    }

    @PostMapping
    public ResponseEntity<Provincia> create(@RequestBody Provincia c) {
        Provincia created = service.create(c);
        return ResponseEntity
                .created(URI.create("/api/provincia/" + created.getCodigo()))
                .body(created);
    }

    @PutMapping("/{codigo}")
    public Provincia update(@PathVariable String codigo, @RequestBody Provincia c) {
        return service.update(codigo, c);
    }

    @DeleteMapping("/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteByCodigo(@PathVariable String codigo) {
        service.deleteByCodigo(codigo);
    }
}