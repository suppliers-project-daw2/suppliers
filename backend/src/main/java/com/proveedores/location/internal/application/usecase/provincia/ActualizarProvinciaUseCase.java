package com.proveedores.location.internal.application.usecase.provincia;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proveedores.location.internal.domain.model.Provincia;
import com.proveedores.location.internal.domain.service.ProvinciaService;

@Service
public class ActualizarProvinciaUseCase {
    private final ProvinciaService service;

    public ActualizarProvinciaUseCase(ProvinciaService service) {
        this.service = service;
    }

    @Transactional
    public Provincia execute(String codigo, String nuevoNombre, Integer nuevaComunidadId) {
        return service.update(codigo, nuevoNombre, nuevaComunidadId);
    }
}
