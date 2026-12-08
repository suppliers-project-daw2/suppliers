package com.proveedores.comunidadautonoma.domain.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.proveedores.comunidadautonoma.domain.exception.ResourceNotFoundException;
import com.proveedores.comunidadautonoma.domain.model.ComunidadAutonoma;
import com.proveedores.comunidadautonoma.domain.repository.ComunidadAutonomaRepository;
import com.proveedores.comunidadautonoma.domain.service.ComunidadAutonomaService;

@Service
public class ComunidadAutonomaServiceImpl implements ComunidadAutonomaService {

    private final ComunidadAutonomaRepository repository;

    public ComunidadAutonomaServiceImpl(ComunidadAutonomaRepository repository) {
        this.repository = repository;
    }

    @Override
    public ComunidadAutonoma getByCodigo(String codigo) {
        return repository.findByCodigo(codigo).orElseThrow(() -> new ResourceNotFoundException("Comunidad Autónoma no encontrada: " + codigo));
    }

    @Override
    public List<ComunidadAutonoma> findAll() {
        return repository.findAll();
    }

    @Override
    public ComunidadAutonoma create(ComunidadAutonoma c) {
        return repository.insert(c);
    }

    @Override
    public ComunidadAutonoma update(String codigo, ComunidadAutonoma c) {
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