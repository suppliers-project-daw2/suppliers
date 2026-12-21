package com.proveedores.location.internal.application.usecase.comunidadautonoma;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proveedores.location.internal.domain.model.ComunidadAutonoma;
import com.proveedores.location.internal.domain.service.ComunidadAutonomaService;

@Service
public class ActualizarComunidadAutonomaUseCase {
    private final ComunidadAutonomaService service;

    public ActualizarComunidadAutonomaUseCase(ComunidadAutonomaService service) {
        this.service = service;
    }

    @Transactional
    public ComunidadAutonoma execute(String codigo, String nuevoNombre) {
        return service.update(codigo, nuevoNombre);
    }
}
