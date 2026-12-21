package com.proveedores.location.internal.persistence.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.proveedores.location.internal.persistence.dao.entity.ComunidadAutonomaEntity;
import com.proveedores.location.internal.persistence.dao.entity.MunicipioEntity;
import com.proveedores.location.internal.persistence.dao.entity.ProvinciaEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class LocationDaoImpl {

    @PersistenceContext
    private EntityManager entityManager;

    public List<ComunidadAutonomaEntity> findAllComunidades() {
        return entityManager.createQuery(
                        "select c from ComunidadAutonomaEntity c order by c.nombre",
                        ComunidadAutonomaEntity.class)
                .getResultList();
    }

    public Optional<ComunidadAutonomaEntity> findComunidadById(Integer id) {
        return Optional.ofNullable(entityManager.find(ComunidadAutonomaEntity.class, id));
    }

    public void saveComunidad(ComunidadAutonomaEntity entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    public void deleteComunidad(Integer id) {
        findComunidadById(id).ifPresent(entityManager::remove);
    }

    public List<ProvinciaEntity> findProvinciasByComunidad(Integer comunidadAutonomaId) {
        return entityManager.createQuery(
                        "select p from ProvinciaEntity p where p.comunidadAutonoma.id = :id order by p.nombre",
                        ProvinciaEntity.class)
                .setParameter("id", comunidadAutonomaId)
                .getResultList();
    }

    public void saveProvincia(ProvinciaEntity entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    public void deleteProvincia(Integer id) {
        Optional.ofNullable(entityManager.find(ProvinciaEntity.class, id)).ifPresent(entityManager::remove);
    }

    public List<MunicipioEntity> findMunicipiosByProvincia(Integer provinciaId) {
        return entityManager.createQuery(
                        "select m from MunicipioEntity m where m.provincia.id = :id order by m.nombre",
                        MunicipioEntity.class)
                .setParameter("id", provinciaId)
                .getResultList();
    }

    public void saveMunicipio(MunicipioEntity entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    public void deleteMunicipio(Integer id) {
        Optional.ofNullable(entityManager.find(MunicipioEntity.class, id)).ifPresent(entityManager::remove);
    }
}
