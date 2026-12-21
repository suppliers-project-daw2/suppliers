package com.proveedores.location.internal.persistence.repository.mapper;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Component;

import com.proveedores.location.internal.domain.model.Municipio;
import com.proveedores.location.internal.domain.model.Provincia;
import com.proveedores.location.internal.persistence.dao.entity.ProvinciaEntity;

@Component
public class ProvinciaEntityMapper {
    public Provincia toDomain(ProvinciaEntity entity, List<Municipio> municipios) {
        if (entity == null) return null;
        return new Provincia(
                entity.getId(),
                entity.getCodigo(),
                entity.getNombre(),
                entity.getComunidadAutonomaId(),
                municipios);
    }

    public Provincia toDomain(ProvinciaEntity entity) {
        return toDomain(entity, Collections.emptyList());
    }

    public ProvinciaEntity toEntity(Provincia domain) {
        if (domain == null) return null;
        return new ProvinciaEntity(domain.getId(), domain.getCodigo(), domain.getNombre());
    }
}
