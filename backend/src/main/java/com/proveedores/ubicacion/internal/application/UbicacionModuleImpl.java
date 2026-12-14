package com.proveedores.ubicacion.internal.application;

import com.proveedores.ubicacion.internal.domain.model.*;
import com.proveedores.ubicacion.internal.persistence.dao.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UbicacionModuleImpl {

    private final ComunidadAutonomaDao caDao;
    private final ProvinciaDao pDao;
    private final MunicipioModule mModule;

    public UbicacionModuleImpl(ComunidadAutonomaDao caDao, ProvinciaDao pDao, MunicipioModule mModule) {
        this.caDao = caDao;
        this.pDao = pDao;
        this.mModule = mModule;
    }

    // Comunidad Autonoma methods
    public List<ComunidadAutonoma> listarTodasComunidades() {
        return caDao.findAll();
    }

    public ComunidadAutonoma obtenerComunidad(String codigo) {
        return caDao.findByCodigo(codigo);
    }

    public ComunidadAutonoma crearComunidad(ComunidadAutonoma c) {
        return caDao.save(c);
    }

    public ComunidadAutonoma actualizarComunidad(String codigo, ComunidadAutonoma c) {
        c.setCodigo(codigo);
        return caDao.save(c);
    }

    public void eliminarComunidad(String codigo) {
        caDao.deleteByCodigo(codigo);
    }

    // Province methods
    public List<Provincia> listarTodasProvincias() {
        return pDao.findAll();
    }

    public Provincia obtenerProvincia(String codigo) {
        return pDao.findByCodigo(codigo);
    }

    public Provincia crearProvincia(Provincia p) {
        return pDao.save(p);
    }

    public Provincia actualizarProvincia(String codigo, Provincia p) {
        p.setCodigo(codigo);
        return pDao.save(p);
    }

    public void eliminarProvincia(String codigo) {
        pDao.deleteByCodigo(codigo);
    }

    // Municipality methods (delegated to module)
    public List<Municipio> listarTodosMunicipios() {
        return mModule.listarTodosMunicipios();
    }

    public Municipio obtenerMunicipio(String codigo) {
        return mModule.obtenerMunicipio(codigo);
    }

    public Municipio crearMunicipio(Municipio m) {
        return mModule.crearMunicipio(m);
    }

    public Municipio actualizarMunicipio(String codigo, Municipio m) {
        return mModule.actualizarMunicipio(codigo, m);
    }

    public void eliminarMunicipio(String codigo) {
        mModule.eliminarMunicipio(codigo);
    }
}