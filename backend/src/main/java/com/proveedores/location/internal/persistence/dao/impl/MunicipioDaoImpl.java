package com.proveedores.location.internal.persistence.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.proveedores.location.internal.persistence.dao.entity.MunicipioEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class MunicipioDaoImpl {
    @PersistenceContext
    private EntityManager em;

    public List<MunicipioEntity> findByProvinciaId(Integer provinciaId) {
        return em.createQuery(
                        "SELECT m FROM MunicipioEntity m WHERE m.provincia.id = :id ORDER BY m.codigoIne",
                        MunicipioEntity.class)
                .setParameter("id", provinciaId)
                .getResultList();
    }

    public Optional<MunicipioEntity> findById(Integer id) {
        return Optional.ofNullable(em.find(MunicipioEntity.class, id));
    }

    public Optional<MunicipioEntity> findByCodigo(String codigo) {
        return em.createQuery(
                        "SELECT m FROM MunicipioEntity m WHERE m.codigoIne = :codigo",
                        MunicipioEntity.class)
                .setParameter("codigo", codigo)
                .getResultStream()
                .findFirst();
    }

    public boolean existsByProvinciaId(Integer provinciaId) {
        Long count = em.createQuery(
                        "SELECT COUNT(m) FROM MunicipioEntity m WHERE m.provincia.id = :id",
                        Long.class)
                .setParameter("id", provinciaId)
                .getSingleResult();
        return count > 0;
    }

    public MunicipioEntity save(MunicipioEntity entity) {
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
