package com.proveedores.location.internal.domain.repository;

import java.util.List;
import java.util.Optional;

import com.proveedores.location.internal.domain.model.Municipio;

public interface MunicipioRepository {
    List<Municipio> findByProvinciaId(Integer provinciaId);
    Optional<Municipio> findById(Integer id);
    Optional<Municipio> findByCodigo(String codigo);
    boolean existsByProvinciaId(Integer provinciaId);
    Municipio save(Municipio municipio);
    void deleteByCodigo(String codigo);
}
