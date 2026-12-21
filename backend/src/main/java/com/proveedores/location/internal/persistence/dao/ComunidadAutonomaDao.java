package com.proveedores.location.internal.persistence.dao;

import com.proveedores.location.internal.persistence.dao.entity.ComunidadAutonomaEntity;
import java.util.List;
import java.util.Optional;

public interface ComunidadAutonomaDao {
    List<ComunidadAutonomaEntity> findAll();
    Optional<ComunidadAutonomaEntity> findByCodigo(String codigo);
    ComunidadAutonomaEntity save(ComunidadAutonomaEntity entity);
    void deleteByCodigo(String codigo);
}