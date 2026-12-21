package com.proveedores.location.internal.domain.service;

import java.util.List;
import java.util.Optional;

import com.proveedores.location.internal.domain.model.Provincia;

public interface ProvinciaService {
    List<Provincia> findByComunidad(Integer comunidadAutonomaId);
    List<Provincia> findAll();
    Optional<Provincia> findById(Integer id);
    Optional<Provincia> findByCodigo(String codigo);
    Provincia create(String codigo, String nombre, Integer comunidadAutonomaId);
    Provincia update(String codigo, String nuevoNombre, Integer nuevaComunidadId);
    void delete(String codigo);
}
