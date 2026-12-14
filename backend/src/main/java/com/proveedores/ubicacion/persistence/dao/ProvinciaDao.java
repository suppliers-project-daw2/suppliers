package com.proveedores.ubicacion.persistence.dao;

import com.proveedores.ubicacion.domain.model.Provincia;
import java.util.List;

public interface ProvinciaDao {
    List<Provincia> findAll();
    Provincia findByCodigo(String codigo);
    Provincia save(Provincia c);
    void deleteByCodigo(String codigo);
}