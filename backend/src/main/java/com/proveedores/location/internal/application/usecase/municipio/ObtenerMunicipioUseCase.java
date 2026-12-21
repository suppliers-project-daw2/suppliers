package com.proveedores.location.internal.application.usecase.municipio;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proveedores.location.internal.domain.model.Municipio;
import com.proveedores.location.internal.domain.service.MunicipioService;

@Service
public class ObtenerMunicipioUseCase {
    private final MunicipioService service;

    public ObtenerMunicipioUseCase(MunicipioService service) {
        this.service = service;
    }

    @Transactional(readOnly = true)
    public List<Municipio> executePorProvincia(Integer provinciaId) {
        return service.findByProvincia(provinciaId);
    }

    @Transactional(readOnly = true)
    public Optional<Municipio> executePorCodigo(String codigo) {
        return service.findByCodigo(codigo);
    }

    @Transactional(readOnly = true)
    public Optional<Municipio> executePorId(Integer id) {
        return service.findById(id);
    }
}
