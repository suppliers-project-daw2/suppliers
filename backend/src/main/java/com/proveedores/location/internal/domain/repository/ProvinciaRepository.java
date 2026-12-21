package com.proveedores.location.internal.domain.repository;

import java.util.List;
import java.util.Optional;

import com.proveedores.location.internal.domain.model.Provincia;

public interface ProvinciaRepository {
    List<Provincia> findByComunidadAutonomaId(Integer comunidadAutonomaId);
    List<Provincia> findAll();
    Optional<Provincia> findById(Integer id);
    Optional<Provincia> findByCodigo(String codigo);
    boolean existsByComunidadAutonomaId(Integer comunidadAutonomaId);
    Provincia save(Provincia provincia);
    void deleteByCodigo(String codigo);
}
