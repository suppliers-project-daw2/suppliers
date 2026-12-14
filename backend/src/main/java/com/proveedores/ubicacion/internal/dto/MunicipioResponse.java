package com.proveedores.ubicacion.internal.dto;

public class MunicipioResponse {
    private String codigo;
    private String nombre;
    private String provinciaCodigo;

    public MunicipioResponse() {}

    public MunicipioResponse(String codigo, String nombre, String provinciaCodigo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.provinciaCodigo = provinciaCodigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getProvinciaCodigo() {
        return provinciaCodigo;
    }

    public void setProvinciaCodigo(String provinciaCodigo) {
        this.provinciaCodigo = provinciaCodigo;
    }
}