package com.proveedores.location.internal.persistence.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.proveedores.location.internal.persistence.dao.entity.ComunidadAutonomaEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class ComunidadAutonomaDaoImpl {
    @PersistenceContext
    private EntityManager em;

    public List<ComunidadAutonomaEntity> findAll() {
        return em.createQuery(
                        "SELECT c FROM ComunidadAutonomaEntity c ORDER BY c.codigoIne",
                        ComunidadAutonomaEntity.class)
                .getResultList();
    }

    public Optional<ComunidadAutonomaEntity> findById(Integer id) {
        return Optional.ofNullable(em.find(ComunidadAutonomaEntity.class, id));
    }

    public Optional<ComunidadAutonomaEntity> findByCodigo(String codigo) {
        return em.createQuery(
                        "SELECT c FROM ComunidadAutonomaEntity c WHERE c.codigoIne = :codigo",
                        ComunidadAutonomaEntity.class)
                .setParameter("codigo", codigo)
                .getResultStream()
                .findFirst();
    }

    public ComunidadAutonomaEntity save(ComunidadAutonomaEntity entity) {
        if (entity.getId() == null) {
            em.persist(entity);
            return entity;
        }
        return em.merge(entity);
    }

    public void deleteByCodigo(String codigo) {
        findByCodigo(codigo).ifPresent(em::remove);
    }
}
