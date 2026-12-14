package com.proveedores.ubicacion.persistence.dao;

import com.proveedores.ubicacion.domain.model.Ubicacion;
import java.util.List;

public interface UbicacionDao {
    List<Ubicacion> findAll();
    Ubicacion findByCodigo(String codigo);
    Ubicacion save(Ubicacion ubicacion);
    void deleteByCodigo(String codigo);
}