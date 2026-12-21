package com.proveedores.location.internal.domain.model;

import java.util.Collections;
import java.util.List;

public class Provincia {
    private Integer id;
    private String codigo;
    private String nombre;
    private Integer comunidadAutonomaId;
    private  List<Municipio> municipios;

    public Provincia(String codigo, String nombre, Integer comunidadAutonomaId, List<Municipio> municipios) {
        this(null, codigo, nombre, comunidadAutonomaId, municipios);
    }

    public Provincia(String codigo, String nombre, Integer comunidadAutonomaId) {
        this(null, codigo, nombre, comunidadAutonomaId, Collections.emptyList());
    }

    public Provincia(Integer id, String codigo, String nombre, Integer comunidadAutonomaId,
                     List<Municipio> municipios) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.comunidadAutonomaId = comunidadAutonomaId;
        this.municipios = municipios != null ? List.copyOf(municipios) : Collections.emptyList();
    }

    public Provincia(Integer id, String codigo, String nombre, Integer comunidadAutonomaId) {
        this(id, codigo, nombre, comunidadAutonomaId, Collections.emptyList());
    }

    public Integer getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public Integer getComunidadAutonomaId() { return comunidadAutonomaId; }
    public List<Municipio> getMunicipios() { return municipios; }
}
