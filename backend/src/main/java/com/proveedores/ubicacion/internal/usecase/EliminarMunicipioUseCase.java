package com.proveedores.ubicacion.internal.usecase;

import com.proveedores.ubicacion.internal.domain.model.Municipio;
import com.proveedores.ubicacion.internal.persistence.dao.MunicipioDao;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class EliminarMunicipioUseCase {

    private final MunicipioDao municipioDao;

    public EliminarMunicipioUseCase(MunicipioDao municipioDao) {
        this.municipioDao = municipioDao;
    }

    @Transactional
    public void execute(String codigo) {
        Municipio existing = municipioDao.findByCodigo(codigo);
        if (existing != null) {
            municipioDao.deleteByCodigo(codigo);
        }
    }
}