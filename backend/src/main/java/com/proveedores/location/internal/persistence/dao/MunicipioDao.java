package com.proveedores.location.internal.persistence.dao;

import java.util.List;
import java.util.Optional;

import com.proveedores.location.internal.persistence.dao.entity.MunicipioEntity;

public interface MunicipioDao {
    List<MunicipioEntity> findByProvinciaId(Integer provinciaId);
    Optional<MunicipioEntity> findByCodigo(String codigo);
    MunicipioEntity save(MunicipioEntity entity);
    void deleteByCodigo(String codigo);
}
