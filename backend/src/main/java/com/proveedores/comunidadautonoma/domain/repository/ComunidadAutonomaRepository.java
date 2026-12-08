package com.proveedores.comunidadautonoma.domain.repository;

import java.util.List;
import java.util.Optional;

import com.proveedores.comunidadautonoma.domain.model.ComunidadAutonoma;


public interface ComunidadAutonomaRepository {

    Optional<ComunidadAutonoma> findByCodigo(String codigo);

    List<ComunidadAutonoma> findAll();
    ComunidadAutonoma insert (ComunidadAutonoma c);

    ComunidadAutonoma update (ComunidadAutonoma c);

    void deleteByCodigo(String codigo);
}