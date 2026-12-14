package com.proveedores.ubicacion.domain.service.impl;

import com.proveedores.ubicacion.domain.model.Ubicacion;
import com.proveedores.ubicacion.domain.service.UbicacionService;
import com.proveedores.ubicacion.persistence.dao.UbicacionDao;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class UbicacionServiceImpl implements UbicacionService {

    private final UbicacionDao ubicacionDao;

    public UbicacionServiceImpl(UbicacionDao ubicacionDao) {
        this.ubicacionDao = ubicacionDao;
    }

    @Override
    public List<Ubicacion> findAll() {
        return ubicacionDao.findAll().stream()
                .collect(Collectors.toList());
    }

    @Override
    public Ubicacion findByCodigo(String codigo) {
        return ubicacionDao.findByCodigo(codigo);
    }

    @Override
    public Ubicacion create(Ubicacion ubicacion) {
        return ubicacionDao.save(ubicacion);
    }

    @Override
    public Ubicacion update(String codigo, Ubicacion ubicacion) {
        ubicacion.setCodigo(codigo);
        return ubicacionDao.save(ubicacion);
    }

    @Override
    public void deleteByCodigo(String codigo) {
        ubicacionDao.deleteByCodigo(codigo);
    }
}