package com.proveedores.location.internal.domain.service;

import java.util.List;
import java.util.Optional;

import com.proveedores.location.internal.domain.model.ComunidadAutonoma;

public interface ComunidadAutonomaService {
    List<ComunidadAutonoma> findAll();
    Optional<ComunidadAutonoma> findById(Integer id);
    Optional<ComunidadAutonoma> findByCodigo(String codigo);
    ComunidadAutonoma create(String codigo, String nombre);
    ComunidadAutonoma update(String codigo, String nuevoNombre);
    void delete(String codigo);
}
