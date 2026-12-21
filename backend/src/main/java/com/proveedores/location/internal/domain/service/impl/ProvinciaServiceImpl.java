package com.proveedores.location.internal.domain.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.proveedores.location.internal.domain.model.Provincia;
import com.proveedores.location.internal.domain.repository.ComunidadAutonomaRepository;
import com.proveedores.location.internal.domain.repository.MunicipioRepository;
import com.proveedores.location.internal.domain.repository.ProvinciaRepository;
import com.proveedores.location.internal.domain.service.ProvinciaService;

@Service
public class ProvinciaServiceImpl implements ProvinciaService {

    private final ProvinciaRepository provinciaRepository;
    private final ComunidadAutonomaRepository comunidadRepository;
    private final MunicipioRepository municipioRepository;

    public ProvinciaServiceImpl(ProvinciaRepository provinciaRepository,
                                ComunidadAutonomaRepository comunidadRepository,
                                MunicipioRepository municipioRepository) {
        this.provinciaRepository = provinciaRepository;
        this.comunidadRepository = comunidadRepository;
        this.municipioRepository = municipioRepository;
    }

    @Override
    public List<Provincia> findByComunidad(Integer comunidadAutonomaId) {
        return provinciaRepository.findByComunidadAutonomaId(comunidadAutonomaId);
    }

    @Override
    public List<Provincia> findAll() {
        return provinciaRepository.findAll();
    }

    @Override
    public Optional<Provincia> findById(Integer id) {
        return provinciaRepository.findById(id);
    }

    @Override
    public Optional<Provincia> findByCodigo(String codigo) {
        return provinciaRepository.findByCodigo(codigo);
    }

    @Override
    public Provincia create(String codigo, String nombre, Integer comunidadAutonomaId) {
        comunidadRepository.findById(comunidadAutonomaId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe la comunidad autÃ³noma con id " + comunidadAutonomaId));

        return provinciaRepository.save(new Provincia(codigo, nombre, comunidadAutonomaId));
    }

    @Override
    public Provincia update(String codigo, String nuevoNombre, Integer nuevaComunidadId) {
        Provincia existente = provinciaRepository.findByCodigo(codigo)
                .orElseThrow(() -> new IllegalArgumentException("No existe la provincia con cÃ³digo " + codigo));

        comunidadRepository.findById(nuevaComunidadId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe la comunidad autÃ³noma con id " + nuevaComunidadId));

        return provinciaRepository.save(new Provincia(
                existente.getId(),
                existente.getCodigo(),
                nuevoNombre,
                nuevaComunidadId,
                existente.getMunicipios()));
    }

    @Override
    public void delete(String codigo) {
        Provincia existente = provinciaRepository.findByCodigo(codigo)
                .orElseThrow(() -> new IllegalArgumentException("No existe la provincia con cÃ³digo " + codigo));

        if (municipioRepository.existsByProvinciaId(existente.getId())) {
            throw new IllegalStateException("No se puede borrar la provincia porque tiene municipios asociados");
        }

        provinciaRepository.deleteByCodigo(codigo);
    }
}
