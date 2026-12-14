package com.proveedores.ubicacion.internal.usecase;

import com.proveedores.ubicacion.internal.domain.model.Municipio;
import com.proveedores.ubicacion.internal.persistence.dao.MunicipioDao;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class ActualizarMunicipioNombreUseCase {

    private final MunicipioDao municipioDao;

    public ActualizarMunicipioNombreUseCase(MunicipioDao municipioDao) {
        this.municipioDao = municipioDao;
    }

    @Transactional
    public Municipio execute(Municipio m) {
        Municipio existing = municipioDao.findByCodigo(m.getCodigo());
        if (existing != null) {
            existing.setNombre(m.getNombre());
            return municipioDao.save(existing);
        }
        return null;
    }
}