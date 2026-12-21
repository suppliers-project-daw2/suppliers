package com.proveedores.location.internal.persistence.repository.mapper;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Component;

import com.proveedores.location.internal.domain.model.ComunidadAutonoma;
import com.proveedores.location.internal.domain.model.Provincia;
import com.proveedores.location.internal.persistence.dao.entity.ComunidadAutonomaEntity;

@Component
public class ComunidadAutonomaEntityMapper {
    public ComunidadAutonoma toDomain(ComunidadAutonomaEntity entity, List<Provincia> provincias) {
        if (entity == null) return null;
        return new ComunidadAutonoma(entity.getId(), entity.getCodigo(), entity.getNombre(), provincias);
    }

    public ComunidadAutonoma toDomain(ComunidadAutonomaEntity entity) {
        return toDomain(entity, Collections.emptyList());
    }

    public ComunidadAutonomaEntity toEntity(ComunidadAutonoma domain) {
        if (domain == null) return null;
        return new ComunidadAutonomaEntity(domain.getId(), domain.getCodigo(), domain.getNombre());
    }
}
