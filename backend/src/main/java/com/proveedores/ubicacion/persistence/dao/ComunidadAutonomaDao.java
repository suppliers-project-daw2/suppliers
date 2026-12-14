package com.proveedores.ubicacion.persistence.dao;

import com.proveedores.ubicacion.domain.model.ComunidadAutonoma;
import java.util.List;

public interface ComunidadAutonomaDao {
    List<ComunidadAutonoma> findAll();
    ComunidadAutonoma findByCodigo(String codigo);
    ComunidadAutonoma save(ComunidadAutonoma c);
    void deleteByCodigo(String codigo);
}