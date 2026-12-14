package com.proveedores.ubicacion.internal.usecase;

import com.proveedores.ubicacion.internal.domain.model.Municipio;
import com.proveedores.ubicacion.internal.persistence.dao.MunicipioDao;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class CrearMunicipioUseCase {

    private final MunicipioDao municipioDao;

    public CrearMunicipioUseCase(MunicipioDao municipioDao) {
        this.municipioDao = municipioDao;
    }

    @Transactional
    public Municipio execute(Municipio m) {
        return municipioDao.save(m);
    }
}