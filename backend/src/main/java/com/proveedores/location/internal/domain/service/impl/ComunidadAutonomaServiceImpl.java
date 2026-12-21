package com.proveedores.location.internal.domain.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.proveedores.location.internal.domain.model.ComunidadAutonoma;
import com.proveedores.location.internal.domain.repository.ComunidadAutonomaRepository;
import com.proveedores.location.internal.domain.repository.ProvinciaRepository;
import com.proveedores.location.internal.domain.service.ComunidadAutonomaService;

@Service
public class ComunidadAutonomaServiceImpl implements ComunidadAutonomaService {

    private final ComunidadAutonomaRepository comunidadRepository;
    private final ProvinciaRepository provinciaRepository;

    public ComunidadAutonomaServiceImpl(ComunidadAutonomaRepository comunidadRepository,
                                        ProvinciaRepository provinciaRepository) {
        this.comunidadRepository = comunidadRepository;
        this.provinciaRepository = provinciaRepository;
    }

    @Override
    public List<ComunidadAutonoma> findAll() {
        return comunidadRepository.findAll();
    }

    @Override
    public Optional<ComunidadAutonoma> findById(Integer id) {
        return comunidadRepository.findById(id);
    }

    @Override
    public Optional<ComunidadAutonoma> findByCodigo(String codigo) {
        return comunidadRepository.findByCodigo(codigo);
    }

    @Override
    public ComunidadAutonoma create(String codigo, String nombre) {
        if (comunidadRepository.findByCodigo(codigo).isPresent()) {
            throw new IllegalArgumentException("Ya existe una comunidad autÃ³noma con el cÃ³digo " + codigo);
        }
        return comunidadRepository.save(new ComunidadAutonoma(codigo, nombre));
    }

    @Override
    public ComunidadAutonoma update(String codigo, String nuevoNombre) {
        ComunidadAutonoma existente = comunidadRepository.findByCodigo(codigo)
                .orElseThrow(() -> new IllegalArgumentException("No existe la comunidad autÃ³noma con cÃ³digo " + codigo));

        return comunidadRepository.save(new ComunidadAutonoma(
                existente.getId(),
                existente.getCodigo(),
                nuevoNombre,
                existente.getProvincias()));
    }

    @Override
    public void delete(String codigo) {
        ComunidadAutonoma existente = comunidadRepository.findByCodigo(codigo)
                .orElseThrow(() -> new IllegalArgumentException("No existe la comunidad autÃ³noma con cÃ³digo " + codigo));

        if (provinciaRepository.existsByComunidadAutonomaId(existente.getId())) {
            throw new IllegalStateException("No se puede borrar la comunidad autÃ³noma porque tiene provincias asociadas");
        }

        comunidadRepository.deleteByCodigo(codigo);
    }
}
