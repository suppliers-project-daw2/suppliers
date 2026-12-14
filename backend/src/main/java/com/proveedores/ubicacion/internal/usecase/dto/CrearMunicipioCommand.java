package com.proveedores.ubicacion.internal.usecase.dto;

public class CrearMunicipioCommand {
    private String codigo;
    private String nombre;
    private String provinciaCodigo;

    public CrearMunicipioCommand() {}

    public CrearMunicipioCommand(String codigo, String nombre, String provinciaCodigo) {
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