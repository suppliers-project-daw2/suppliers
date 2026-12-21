package com.proveedores.location.internal.persistence.dao;

import java.util.List;
import java.util.Optional;

import com.proveedores.location.internal.persistence.dao.entity.ProvinciaEntity;

public interface ProvinciaDao {
    List<ProvinciaEntity> findByComunidadAutonomaId(Integer comunidadAutonomaId);
    Optional<ProvinciaEntity> findByCodigo(String codigo);
    ProvinciaEntity save(ProvinciaEntity entity);
    void deleteByCodigo(String codigo);
}
