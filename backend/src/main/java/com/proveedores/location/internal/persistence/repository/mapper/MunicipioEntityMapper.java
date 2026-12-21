package com.proveedores.location.internal.persistence.repository.mapper;

import org.springframework.stereotype.Component;

import com.proveedores.location.internal.domain.model.Municipio;
import com.proveedores.location.internal.persistence.dao.entity.MunicipioEntity;

@Component
public class MunicipioEntityMapper {
    public Municipio toDomain(MunicipioEntity entity) {
        if (entity == null) return null;
        return new Municipio(entity.getId(), entity.getCodigo(), entity.getNombre(), entity.getProvinciaId());
    }

    public MunicipioEntity toEntity(Municipio domain) {
        if (domain == null) return null;
        return new MunicipioEntity(domain.getId(), domain.getCodigo(), domain.getNombre());
    }
}
