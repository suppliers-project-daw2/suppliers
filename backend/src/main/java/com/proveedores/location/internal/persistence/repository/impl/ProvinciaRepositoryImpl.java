package com.proveedores.location.internal.persistence.repository.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.proveedores.location.internal.domain.model.Provincia;
import com.proveedores.location.internal.domain.repository.ProvinciaRepository;
import com.proveedores.location.internal.persistence.dao.entity.ComunidadAutonomaEntity;
import com.proveedores.location.internal.persistence.dao.entity.ProvinciaEntity;
import com.proveedores.location.internal.persistence.dao.impl.ComunidadAutonomaDaoImpl;
import com.proveedores.location.internal.persistence.dao.impl.ProvinciaDaoImpl;
import com.proveedores.location.internal.persistence.repository.mapper.ProvinciaEntityMapper;

@Repository
public class ProvinciaRepositoryImpl implements ProvinciaRepository {
    private final ProvinciaDaoImpl dao;
    private final ComunidadAutonomaDaoImpl comunidadAutonomaDao;
    private final ProvinciaEntityMapper mapper;

    public ProvinciaRepositoryImpl(
            ProvinciaDaoImpl dao,
            ComunidadAutonomaDaoImpl comunidadAutonomaDao,
            ProvinciaEntityMapper mapper) {
        this.dao = dao;
        this.comunidadAutonomaDao = comunidadAutonomaDao;
        this.mapper = mapper;
    }

    @Override
    public List<Provincia> findByComunidadAutonomaId(Integer comunidadAutonomaId) {
        return dao.findByComunidadAutonomaId(comunidadAutonomaId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<Provincia> findAll() {
        return dao.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Optional<Provincia> findById(Integer id) {
        return dao.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Provincia> findByCodigo(String codigo) {
        return dao.findByCodigo(codigo).map(mapper::toDomain);
    }

    @Override
    public boolean existsByComunidadAutonomaId(Integer comunidadAutonomaId) {
        return dao.existsByComunidadAutonomaId(comunidadAutonomaId);
    }

    @Override
    public Provincia save(Provincia p) {
        ComunidadAutonomaEntity comunidad = comunidadAutonomaDao.findById(p.getComunidadAutonomaId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe la comunidad autónoma con id " + p.getComunidadAutonomaId()));

        Optional<ProvinciaEntity> existente = p.getId() != null
                ? dao.findById(p.getId())
                : dao.findByCodigo(p.getCodigo());

        ProvinciaEntity entity = existente
                .map(e -> {
                    e.setNombre(p.getNombre());
                    e.setComunidadAutonoma(comunidad);
                    return e;
                })
                .orElseGet(() -> {
                    ProvinciaEntity nueva = mapper.toEntity(p);
                    nueva.setComunidadAutonoma(comunidad);
                    return nueva;
                });

        return mapper.toDomain(dao.save(entity));
    }

    @Override
    public void deleteByCodigo(String codigo) {
        dao.deleteByCodigo(codigo);
    }
}
