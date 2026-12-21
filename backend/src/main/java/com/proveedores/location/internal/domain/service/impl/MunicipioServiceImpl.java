package com.proveedores.location.internal.domain.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.proveedores.location.internal.domain.model.Municipio;
import com.proveedores.location.internal.domain.repository.MunicipioRepository;
import com.proveedores.location.internal.domain.repository.ProvinciaRepository;
import com.proveedores.location.internal.domain.service.MunicipioService;

@Service
public class MunicipioServiceImpl implements MunicipioService {

    private final MunicipioRepository municipioRepository;
    private final ProvinciaRepository provinciaRepository;

    public MunicipioServiceImpl(MunicipioRepository municipioRepository, ProvinciaRepository provinciaRepository) {
        this.municipioRepository = municipioRepository;
        this.provinciaRepository = provinciaRepository;
    }

    @Override
    public List<Municipio> findByProvincia(Integer provinciaId) {
        return municipioRepository.findByProvinciaId(provinciaId);
    }

    @Override
    public Optional<Municipio> findById(Integer id) {
        return municipioRepository.findById(id);
    }

    @Override
    public Optional<Municipio> findByCodigo(String codigo) {
        return municipioRepository.findByCodigo(codigo);
    }

    @Override
    public Municipio create(String codigo, String nombre, Integer provinciaId) {
        provinciaRepository.findById(provinciaId)
                .orElseThrow(() -> new IllegalArgumentException("No existe la provincia con id " + provinciaId));

        return municipioRepository.save(new Municipio(codigo, nombre, provinciaId));
    }

    @Override
    public Municipio update(String codigo, String nuevoNombre) {
        Municipio existente = municipioRepository.findByCodigo(codigo)
                .orElseThrow(() -> new IllegalArgumentException("No existe el municipio con cÃ³digo " + codigo));

        return municipioRepository.save(new Municipio(
                existente.getId(),
                existente.getCodigo(),
                nuevoNombre,
                existente.getProvinciaId()));
    }

    @Override
    public void delete(String codigo) {
        municipioRepository.findByCodigo(codigo)
                .orElseThrow(() -> new IllegalArgumentException("No existe el municipio con cÃ³digo " + codigo));

        municipioRepository.deleteByCodigo(codigo);
    }
}
