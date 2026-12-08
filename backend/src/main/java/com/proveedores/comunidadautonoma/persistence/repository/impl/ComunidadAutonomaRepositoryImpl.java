package com.proveedores.comunidadautonoma.persistence.repository.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.proveedores.comunidadautonoma.domain.model.ComunidadAutonoma;
import com.proveedores.comunidadautonoma.domain.repository.ComunidadAutonomaRepository;
import com.proveedores.comunidadautonoma.persistence.dao.ComunidadAutonomaDao;

@Repository
public class ComunidadAutonomaRepositoryImpl implements ComunidadAutonomaRepository {

    private final ComunidadAutonomaDao dao;

    public ComunidadAutonomaRepositoryImpl(ComunidadAutonomaDao dao) {
        this.dao = dao;
    }

    @Override
    public Optional<ComunidadAutonoma> findByCodigo(String codigo) {
        return dao.findByCodigo(codigo);
    }

    @Override
    public List<ComunidadAutonoma> findAll() {
        return dao.findAll();
    }

    @Override
    public ComunidadAutonoma insert(ComunidadAutonoma c) {
        return dao.insert(c);
    }

    @Override
    public ComunidadAutonoma update(ComunidadAutonoma c) {
        return dao.update(c);
    }

    @Override
    public void deleteByCodigo(String codigo) {
        dao.deleteByCodigo(codigo);
    }
}