package com.proveedores.location.internal.application.usecase.comunidadautonoma;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proveedores.location.internal.domain.model.ComunidadAutonoma;
import com.proveedores.location.internal.domain.service.ComunidadAutonomaService;

@Service
public class CrearComunidadAutonomaUseCase {
    private final ComunidadAutonomaService service;

    public CrearComunidadAutonomaUseCase(ComunidadAutonomaService service) {
        this.service = service;
    }

    @Transactional
    public ComunidadAutonoma execute(String codigo, String nombre) {
        return service.create(codigo, nombre);
    }
}
