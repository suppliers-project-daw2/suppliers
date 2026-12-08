package com.proveedores.comunidadautonoma.domain.service;

import java.util.List;

import com.proveedores.comunidadautonoma.domain.model.ComunidadAutonoma;

public interface ComunidadAutonomaService {

    ComunidadAutonoma getByCodigo(String codigo);
    
    List<ComunidadAutonoma> findAll();

    ComunidadAutonoma create(ComunidadAutonoma c);
    ComunidadAutonoma update(String codigo, ComunidadAutonoma c);

    void deleteByCodigo(String codigo);
}