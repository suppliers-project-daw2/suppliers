package com.proveedores.provincia.domain.repository;

import java.util.List;
import java.util.Optional;

import com.proveedores.provincia.domain.model.Provincia;


public interface ProvinciaRepository {

    Optional<Provincia> findByCodigo(String codigo);

    List<Provincia> findAll();
    Provincia insert (Provincia c);

    Provincia update (Provincia c);

    void deleteByCodigo(String codigo);
}