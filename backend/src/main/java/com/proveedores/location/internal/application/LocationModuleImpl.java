package com.proveedores.location.internal.application;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proveedores.location.LocationModule;
import com.proveedores.location.dto.ComunidadAutonomaSummary;
import com.proveedores.location.internal.controller.dto.ProvinciaResponse;
import com.proveedores.location.internal.domain.model.ComunidadAutonoma;
import com.proveedores.location.internal.domain.service.ComunidadAutonomaService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
@Transactional(readOnly = true)
public class LocationModuleImpl implements LocationModule {

    private final ComunidadAutonomaService comunidadAutonomaService;

    @PersistenceContext
    private EntityManager em;

    public LocationModuleImpl(ComunidadAutonomaService comunidadAutonomaService) {
        this.comunidadAutonomaService = comunidadAutonomaService;
    }

    @Override
    public List<ComunidadAutonomaSummary> getComunidadesAutonomas() {
        return comunidadAutonomaService.findAll().stream()
                .map(LocationModuleImpl::toSummary)
                .toList();
    }

    @Override
    public Optional<ComunidadAutonomaSummary> findComunidadByCodigo(String codigo) {
        return comunidadAutonomaService.findByCodigo(codigo).map(LocationModuleImpl::toSummary);
    }

    @Override
    public Optional<ComunidadAutonomaSummary> findComunidadById(Integer id) {
        return comunidadAutonomaService.findById(id).map(LocationModuleImpl::toSummary);
    }

    private static ComunidadAutonomaSummary toSummary(ComunidadAutonoma c) {
        return new ComunidadAutonomaSummary(c.getId(), c.getCodigo(), c.getNombre());
    }

    @Override
    public List<ProvinciaResponse> getProvincias() {
        List<com.proveedores.location.internal.persistence.dao.entity.ProvinciaEntity> provincias =
                em.createQuery(
                        "SELECT p FROM com.proveedores.location.internal.persistence.dao.entity.ProvinciaEntity p ORDER BY p.codigoIne",
                        com.proveedores.location.internal.persistence.dao.entity.ProvinciaEntity.class)
                .getResultList();

        return provincias.stream().map(p -> {
            return new com.proveedores.location.internal.controller.dto.ProvinciaResponse(
                    p.getId(),
                    p.getCodigoIne(),
                    p.getNombre(),
                    p.getComunidadAutonomaId()
            );
        }).toList();
    }
}