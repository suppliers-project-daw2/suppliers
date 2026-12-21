package com.proveedores.location.internal.domain.model;

import java.util.Collections;
import java.util.List;

public class ComunidadAutonoma {
    private final Integer id;
    private final String codigo;
    private final String nombre;
    private final List<Provincia> provincias;

    public ComunidadAutonoma(String codigo, String nombre, List<Provincia> provincias) {
        this(null, codigo, nombre, provincias);
    }

    public ComunidadAutonoma(String codigo, String nombre) {
        this(null, codigo, nombre, Collections.emptyList());
    }

    public ComunidadAutonoma(Integer id, String codigo, String nombre, List<Provincia> provincias) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.provincias = provincias != null ? List.copyOf(provincias) : Collections.emptyList();
    }

    public ComunidadAutonoma(Integer id, String codigo, String nombre) {
        this(id, codigo, nombre, Collections.emptyList());
    }

    public Integer getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public List<Provincia> getProvincias() { return provincias; }
}
