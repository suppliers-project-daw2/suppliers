package com.proveedores.location.internal.application.usecase.comunidadautonoma;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proveedores.location.internal.domain.service.ComunidadAutonomaService;

@Service
public class BorrarComunidadAutonomaUseCase {
    private final ComunidadAutonomaService service;

    public BorrarComunidadAutonomaUseCase(ComunidadAutonomaService service) {
        this.service = service;
    }

    @Transactional
    public void execute(String codigo) {
        service.delete(codigo);
    }
}
