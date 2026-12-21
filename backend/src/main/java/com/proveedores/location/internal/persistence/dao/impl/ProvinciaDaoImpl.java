package com.proveedores.location.internal.persistence.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.proveedores.location.internal.persistence.dao.entity.ProvinciaEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class ProvinciaDaoImpl {
    @PersistenceContext
    private EntityManager em;

    public List<ProvinciaEntity> findByComunidadAutonomaId(Integer comunidadAutonomaId) {
        return em.createQuery(
                        "SELECT p FROM ProvinciaEntity p WHERE p.comunidadAutonoma.id = :id ORDER BY p.codigoIne",
                        ProvinciaEntity.class)
                .setParameter("id", comunidadAutonomaId)
                .getResultList();
    }

    @SuppressWarnings("unchecked")
    public List<ProvinciaEntity> findAll() {
        return em.createQuery("SELECT p FROM ProvinciaEntity p ORDER BY p.codigoIne", ProvinciaEntity.class).getResultList();
    }

    public Optional<ProvinciaEntity> findById(Integer id) {
        return Optional.ofNullable(em.find(ProvinciaEntity.class, id));
    }

    public Optional<ProvinciaEntity> findByCodigo(String codigo) {
        return em.createQuery(
                        "SELECT p FROM ProvinciaEntity p WHERE p.codigoIne = :codigo",
                        ProvinciaEntity.class)
                .setParameter("codigo", codigo)
                .getResultStream()
                .findFirst();
    }

    public boolean existsByComunidadAutonomaId(Integer comunidadAutonomaId) {
        Long count = em.createQuery(
                        "SELECT COUNT(p) FROM ProvinciaEntity p WHERE p.comunidadAutonoma.id = :id",
                        Long.class)
                .setParameter("id", comunidadAutonomaId)
                .getSingleResult();
        return count > 0;
    }

    public ProvinciaEntity save(ProvinciaEntity entity) {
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
