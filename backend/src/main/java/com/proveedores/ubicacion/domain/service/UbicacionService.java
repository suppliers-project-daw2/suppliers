package com.proveedores.ubicacion.domain.service;

import com.proveedores.ubicacion.domain.model.Ubicacion;
import java.util.List;

public interface UbicacionService {
    List<Ubicacion> findAll();
    Ubicacion findByCodigo(String codigo);
    Ubicacion create(Ubicacion ubicacion);
    Ubicacion update(String codigo, Ubicacion ubicacion);
    void deleteByCodigo(String codigo);
}