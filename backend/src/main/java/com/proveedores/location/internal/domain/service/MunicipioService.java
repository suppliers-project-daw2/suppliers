package com.proveedores.location.internal.domain.service;

import java.util.List;
import java.util.Optional;

import com.proveedores.location.internal.domain.model.Municipio;

public interface MunicipioService {
    List<Municipio> findByProvincia(Integer provinciaId);
    Optional<Municipio> findById(Integer id);
    Optional<Municipio> findByCodigo(String codigo);
    Municipio create(String codigo, String nombre, Integer provinciaId);
    Municipio update(String codigo, String nuevoNombre);
    void delete(String codigo);
}
