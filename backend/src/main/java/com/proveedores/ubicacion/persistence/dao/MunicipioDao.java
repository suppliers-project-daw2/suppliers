package com.proveedores.ubicacion.persistence.dao;

import com.proveedores.ubicacion.domain.model.Municipio;
import java.util.List;

public interface MunicipioDao {
    List<Municipio> findAll();
    Municipio findByCodigo(String codigo);
    Municipio save(Municipio m);
    void deleteByCodigo(String codigo);
}