package com.proveedores.location.internal.persistence.repository.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.proveedores.location.internal.domain.model.ComunidadAutonoma;
import com.proveedores.location.internal.domain.repository.ComunidadAutonomaRepository;
import com.proveedores.location.internal.persistence.dao.entity.ComunidadAutonomaEntity;
import com.proveedores.location.internal.persistence.dao.impl.ComunidadAutonomaDaoImpl;
import com.proveedores.location.internal.persistence.repository.mapper.ComunidadAutonomaEntityMapper;

@Repository
public class ComunidadAutonomaRepositoryImpl implements ComunidadAutonomaRepository {
    private final ComunidadAutonomaDaoImpl dao;
    private final ComunidadAutonomaEntityMapper mapper;

    public ComunidadAutonomaRepositoryImpl(ComunidadAutonomaDaoImpl dao, ComunidadAutonomaEntityMapper mapper) {
        this.dao = dao;
        this.mapper = mapper;
    }

    @Override
    public List<ComunidadAutonoma> findAll() {
        return dao.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Optional<ComunidadAutonoma> findById(Integer id) {
        return dao.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<ComunidadAutonoma> findByCodigo(String codigo) {
        return dao.findByCodigo(codigo).map(mapper::toDomain);
    }

    @Override
    public ComunidadAutonoma save(ComunidadAutonoma c) {
        Optional<ComunidadAutonomaEntity> existente = c.getId() != null
                ? dao.findById(c.getId())
                : dao.findByCodigo(c.getCodigo());

        ComunidadAutonomaEntity entity = existente
                .map(e -> {
                    e.setNombre(c.getNombre());
                    return e;
                })
                .orElseGet(() -> mapper.toEntity(c));

        return mapper.toDomain(dao.save(entity));
    }

    @Override
    public void deleteByCodigo(String codigo) {
        dao.deleteByCodigo(codigo);
    }
}
