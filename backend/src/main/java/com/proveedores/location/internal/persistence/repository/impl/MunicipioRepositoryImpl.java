package com.proveedores.location.internal.persistence.repository.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.proveedores.location.internal.domain.model.Municipio;
import com.proveedores.location.internal.domain.repository.MunicipioRepository;
import com.proveedores.location.internal.persistence.dao.entity.MunicipioEntity;
import com.proveedores.location.internal.persistence.dao.entity.ProvinciaEntity;
import com.proveedores.location.internal.persistence.dao.impl.MunicipioDaoImpl;
import com.proveedores.location.internal.persistence.dao.impl.ProvinciaDaoImpl;
import com.proveedores.location.internal.persistence.repository.mapper.MunicipioEntityMapper;

@Repository
public class MunicipioRepositoryImpl implements MunicipioRepository {
    private final MunicipioDaoImpl dao;
    private final ProvinciaDaoImpl provinciaDao;
    private final MunicipioEntityMapper mapper;

    public MunicipioRepositoryImpl(MunicipioDaoImpl dao, ProvinciaDaoImpl provinciaDao, MunicipioEntityMapper mapper) {
        this.dao = dao;
        this.provinciaDao = provinciaDao;
        this.mapper = mapper;
    }

    @Override
    public List<Municipio> findByProvinciaId(Integer provinciaId) {
        return dao.findByProvinciaId(provinciaId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public Optional<Municipio> findById(Integer id) {
        return dao.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Municipio> findByCodigo(String codigo) {
        return dao.findByCodigo(codigo).map(mapper::toDomain);
    }

    @Override
    public boolean existsByProvinciaId(Integer provinciaId) {
        return dao.existsByProvinciaId(provinciaId);
    }

    @Override
    public Municipio save(Municipio m) {
        ProvinciaEntity provincia = provinciaDao.findById(m.getProvinciaId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe la provincia con id " + m.getProvinciaId()));

        Optional<MunicipioEntity> existente = m.getId() != null
                ? dao.findById(m.getId())
                : dao.findByCodigo(m.getCodigo());

        MunicipioEntity entity = existente
                .map(e -> {
                    e.setNombre(m.getNombre());
                    e.setProvincia(provincia);
                    return e;
                })
                .orElseGet(() -> {
                    MunicipioEntity nueva = mapper.toEntity(m);
                    nueva.setProvincia(provincia);
                    return nueva;
                });

        return mapper.toDomain(dao.save(entity));
    }

    @Override
    public void deleteByCodigo(String codigo) {
        dao.deleteByCodigo(codigo);
    }
}
