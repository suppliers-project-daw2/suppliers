package com.proveedores.provincia.persistence.dao;

import java.util.List;
import java.util.Optional;

import com.proveedores.provincia.domain.model.Provincia;


public interface ProvinciaDao {

    Optional<Provincia> findByCodigo(String codigo);

    List<Provincia> findAll();

    Provincia insert(Provincia p);

    Provincia update(Provincia p);

    void deleteByCodigo(String codigo);
}