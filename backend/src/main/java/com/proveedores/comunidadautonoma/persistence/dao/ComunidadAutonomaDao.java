package com.proveedores.comunidadautonoma.persistence.dao;

import java.util.List;
import java.util.Optional;

import com.proveedores.comunidadautonoma.domain.model.ComunidadAutonoma;


public interface ComunidadAutonomaDao {

    Optional<ComunidadAutonoma>  findByCodigo(String codigo);

    List<ComunidadAutonoma> findAll();

    ComunidadAutonoma insert(ComunidadAutonoma c);

    ComunidadAutonoma update(ComunidadAutonoma c);

    void deleteByCodigo(String codigo);
}