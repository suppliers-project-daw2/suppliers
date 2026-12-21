package com.proveedores.location.internal.application.usecase.provincia;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proveedores.location.internal.domain.model.Provincia;
import com.proveedores.location.internal.domain.service.ProvinciaService;

@Service
public class ObtenerProvinciaUseCase {
    private final ProvinciaService service;

    public ObtenerProvinciaUseCase(ProvinciaService service) {
        this.service = service;
    }

    @Transactional(readOnly = true)
    public List<Provincia> execute() {
        return service.findAll();
    }

    @Transactional(readOnly = true)
    public List<Provincia> executePorComunidad(Integer comunidadAutonomaId) {
        return service.findByComunidad(comunidadAutonomaId);
    }

    @Transactional(readOnly = true)
    public Optional<Provincia> executePorCodigo(String codigo) {
        return service.findByCodigo(codigo);
    }

    @Transactional(readOnly = true)
    public Optional<Provincia> executePorId(Integer id) {
        return service.findById(id);
    }
}
