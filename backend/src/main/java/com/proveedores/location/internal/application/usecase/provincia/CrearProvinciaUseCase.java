package com.proveedores.location.internal.application.usecase.provincia;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proveedores.location.internal.domain.model.Provincia;
import com.proveedores.location.internal.domain.service.ProvinciaService;

@Service
public class CrearProvinciaUseCase {
    private final ProvinciaService service;

    public CrearProvinciaUseCase(ProvinciaService service) {
        this.service = service;
    }

    @Transactional
    public Provincia execute(String codigo, String nombre, Integer comunidadAutonomaId) {
        return service.create(codigo, nombre, comunidadAutonomaId);
    }
}
