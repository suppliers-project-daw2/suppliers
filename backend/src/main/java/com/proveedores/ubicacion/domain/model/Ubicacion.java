package com.proveedores.ubicacion.domain.model;

public class Ubicacion {

    private String codigo;
    private String nombre;
    private String tipo; // 'PROVINCIA' or 'MUNICIPIO'
    private String codigoPadre; // código de la provincia padre para municipios

    public Ubicacion(String codigo, String nombre, String tipo, String codigoPadre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipo = tipo;
        this.codigoPadre = codigoPadre;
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCodigoPadre() {
        return codigoPadre;
    }

    public void setCodigoPadre(String codigoPadre) {
        this.codigoPadre = codigoPadre;
    }
}