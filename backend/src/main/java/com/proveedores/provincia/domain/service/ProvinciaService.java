package com.proveedores.provincia.domain.service;

import java.util.List;
import com.proveedores.provincia.domain.model.Provincia;

public interface ProvinciaService {

    Provincia getByCodigo(String codigo);
    
    List<Provincia> findAll();

    Provincia create(Provincia c);
    Provincia update(String codigo, Provincia c);

    void deleteByCodigo(String codigo);
}