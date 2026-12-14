package com.proveedores.ubicacion.dto;

public class ProvinciaSummary {
    private String codigo;
    private String nombre;
    private String comunidadAutonomaCodigo;

    public ProvinciaSummary() {}

    public ProvinciaSummary(String codigo, String nombre, String comunidadAutonomaCodigo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.comunidadAutonomaCodigo = comunidadAutonomaCodigo;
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

    public String getComunidadAutonomaCodigo() {
        return comunidadAutonomaCodigo;
    }

    public void setComunidadAutonomaCodigo(String comunidadAutonomaCodigo) {
        this.comunidadAutonomaCodigo = comunidadAutonomaCodigo;
    }
}