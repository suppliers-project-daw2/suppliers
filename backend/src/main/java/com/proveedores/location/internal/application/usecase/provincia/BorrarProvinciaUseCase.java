package com.proveedores.location.internal.application.usecase.provincia;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proveedores.location.internal.domain.service.ProvinciaService;

@Service
public class BorrarProvinciaUseCase {
    private final ProvinciaService service;

    public BorrarProvinciaUseCase(ProvinciaService service) {
        this.service = service;
    }

    @Transactional
    public void execute(String codigo) {
        service.delete(codigo);
    }
}
