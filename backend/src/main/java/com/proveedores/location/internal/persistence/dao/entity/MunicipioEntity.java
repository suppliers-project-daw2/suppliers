package com.proveedores.location.internal.persistence.dao.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "municipio")
public class MunicipioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "codigo_ine", length = 5, nullable = false, unique = true)
    private String codigoIne;

    @Column(nullable = false)
    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provincia_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "comunidadAutonoma"})
    private ProvinciaEntity provincia;

    public MunicipioEntity() {}

    public MunicipioEntity(String codigoIne, String nombre) {
        this(null, codigoIne, nombre);
    }

    public MunicipioEntity(Integer id, String codigoIne, String nombre) {
        this.id = id;
        this.codigoIne = codigoIne;
        this.nombre = nombre;
    }

    public MunicipioEntity(String codigoIne, String nombre, ProvinciaEntity provincia) {
        this(null, codigoIne, nombre, provincia);
    }

    public MunicipioEntity(Integer id, String codigoIne, String nombre, ProvinciaEntity provincia) {
        this.id = id;
        this.codigoIne = codigoIne;
        this.nombre = nombre;
        this.provincia = provincia;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getCodigoIne() { return codigoIne; }
    public void setCodigoIne(String codigoIne) { this.codigoIne = codigoIne; }
    public String getCodigo() { return codigoIne; }
    public void setCodigo(String codigo) { this.codigoIne = codigo; }
    public Integer getProvinciaId() { return provincia != null ? provincia.getId() : null; }
    public String getProvinciaCodigo() { return provincia != null ? provincia.getCodigoIne() : null; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public ProvinciaEntity getProvincia() { return provincia; }
    public void setProvincia(ProvinciaEntity provincia) { this.provincia = provincia; }
}
