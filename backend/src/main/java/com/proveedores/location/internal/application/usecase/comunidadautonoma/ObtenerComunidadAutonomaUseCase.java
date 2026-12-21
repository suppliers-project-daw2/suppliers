package com.proveedores.location.internal.application.usecase.comunidadautonoma;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proveedores.location.internal.domain.model.ComunidadAutonoma;
import com.proveedores.location.internal.domain.service.ComunidadAutonomaService;

@Service
public class ObtenerComunidadAutonomaUseCase {
    private final ComunidadAutonomaService service;

    public ObtenerComunidadAutonomaUseCase(ComunidadAutonomaService service) {
        this.service = service;
    }

    @Transactional(readOnly = true)
    public List<ComunidadAutonoma> execute() {
        return service.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<ComunidadAutonoma> executePorCodigo(String codigo) {
        return service.findByCodigo(codigo);
    }

    @Transactional(readOnly = true)
    public Optional<ComunidadAutonoma> executePorId(Integer id) {
        return service.findById(id);
    }
}
