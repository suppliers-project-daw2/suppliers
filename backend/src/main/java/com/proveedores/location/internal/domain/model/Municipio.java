package com.proveedores.location.internal.domain.model;

public class Municipio {
    private  Integer id;
    private String codigo;
    private  String nombre;
    private  Integer provinciaId;

    public Municipio(String codigo, String nombre, Integer provinciaId) {
        this(null, codigo, nombre, provinciaId);
    }

    public Municipio(Integer id, String codigo, String nombre, Integer provinciaId) {
        if (codigo == null || !codigo.matches("^\\d{5}$")) {
            throw new IllegalArgumentException("El código INE de municipio debe tener exactamente 5 dígitos");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (provinciaId == null || provinciaId <= 0) {
            throw new IllegalArgumentException("El id de provincia es obligatorio");
        }
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.provinciaId = provinciaId;
    }

    public Integer getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public Integer getProvinciaId() { return provinciaId; }
}
