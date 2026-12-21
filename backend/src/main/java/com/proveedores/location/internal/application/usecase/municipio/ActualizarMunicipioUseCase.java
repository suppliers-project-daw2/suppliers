package com.proveedores.location.internal.application.usecase.municipio;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proveedores.location.internal.domain.model.Municipio;
import com.proveedores.location.internal.domain.service.MunicipioService;

@Service
public class ActualizarMunicipioUseCase {
    private final MunicipioService service;

    public ActualizarMunicipioUseCase(MunicipioService service) {
        this.service = service;
    }

    @Transactional
    public Municipio execute(String codigo, String nuevoNombre) {
        return service.update(codigo, nuevoNombre);
    }
}
