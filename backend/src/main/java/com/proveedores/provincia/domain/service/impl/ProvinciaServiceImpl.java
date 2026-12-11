package com.proveedores.provincia.domain.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.proveedores.provincia.domain.exception.ResourceNotFoundException;
import com.proveedores.provincia.domain.model.Provincia;
import com.proveedores.provincia.domain.repository.ProvinciaRepository;
import com.proveedores.provincia.domain.service.ProvinciaService;


@Service
public class ProvinciaServiceImpl implements ProvinciaService {

    private final ProvinciaRepository repository;

    public ProvinciaServiceImpl(ProvinciaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Provincia getByCodigo(String codigo) {
        return repository.findByCodigo(codigo).orElseThrow(() -> new ResourceNotFoundException("Provincia no encontrada: " + codigo));
    }

    @Override
    public List<Provincia> findAll() {
        return repository.findAll();
    }

    @Override
    public Provincia create(Provincia c) {
        return repository.insert(c);
    }

    @Override
    public Provincia update(String codigo, Provincia c) {
        getByCodigo(codigo);
        c.setCodigo(codigo);
        return repository.update(c);
    }

    @Override
    public void deleteByCodigo(String codigo) {
        getByCodigo(codigo);
        repository.deleteByCodigo(codigo);
    }
}