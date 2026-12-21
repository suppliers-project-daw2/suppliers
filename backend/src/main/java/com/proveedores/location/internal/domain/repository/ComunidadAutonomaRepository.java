package com.proveedores.location.internal.domain.repository;

import java.util.List;
import java.util.Optional;

import com.proveedores.location.internal.domain.model.ComunidadAutonoma;

public interface ComunidadAutonomaRepository {
    List<ComunidadAutonoma> findAll();
    Optional<ComunidadAutonoma> findById(Integer id);
    Optional<ComunidadAutonoma> findByCodigo(String codigo);
    ComunidadAutonoma save(ComunidadAutonoma comunidad);
    void deleteByCodigo(String codigo);
}
