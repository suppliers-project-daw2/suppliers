package com.proveedores.location.internal.persistence.dao.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "comunidad_autonoma")
public class ComunidadAutonomaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "codigo_ine", length = 2, nullable = false, unique = true)
    private String codigoIne;

    @Column(nullable = false)
    private String nombre;

    public ComunidadAutonomaEntity() {}

    public ComunidadAutonomaEntity(String codigoIne, String nombre) {
        this(null, codigoIne, nombre);
    }

    public ComunidadAutonomaEntity(Integer id, String codigoIne, String nombre) {
        this.id = id;
        this.codigoIne = codigoIne;
        this.nombre = nombre;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getCodigoIne() { return codigoIne; }
    public void setCodigoIne(String codigoIne) { this.codigoIne = codigoIne; }
    public String getCodigo() { return codigoIne; }
    public void setCodigo(String codigo) { this.codigoIne = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
