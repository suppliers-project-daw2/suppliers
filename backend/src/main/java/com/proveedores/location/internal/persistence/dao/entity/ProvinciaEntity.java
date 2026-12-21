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
@Table(name = "provincia")
public class ProvinciaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "codigo_ine", length = 2, nullable = false, unique = true)
    private String codigoIne;

    @Column(nullable = false)
    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "comunidad_autonoma_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private ComunidadAutonomaEntity comunidadAutonoma;

    public ProvinciaEntity() {}

    public ProvinciaEntity(String codigoIne, String nombre) {
        this(null, codigoIne, nombre);
    }

    public ProvinciaEntity(Integer id, String codigoIne, String nombre) {
        this.id = id;
        this.codigoIne = codigoIne;
        this.nombre = nombre;
    }

    public ProvinciaEntity(String codigoIne, String nombre, ComunidadAutonomaEntity comunidadAutonoma) {
        this(null, codigoIne, nombre, comunidadAutonoma);
    }

    public ProvinciaEntity(Integer id, String codigoIne, String nombre, ComunidadAutonomaEntity comunidadAutonoma) {
        this.id = id;
        this.codigoIne = codigoIne;
        this.nombre = nombre;
        this.comunidadAutonoma = comunidadAutonoma;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getCodigoIne() { return codigoIne; }
    public void setCodigoIne(String codigoIne) { this.codigoIne = codigoIne; }
    public String getCodigo() { return codigoIne; }
    public void setCodigo(String codigo) { this.codigoIne = codigo; }
    public Integer getComunidadAutonomaId() { return comunidadAutonoma != null ? comunidadAutonoma.getId() : null; }
    public String getComunidadAutonomaCodigo() { return comunidadAutonoma != null ? comunidadAutonoma.getCodigoIne() : null; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public ComunidadAutonomaEntity getComunidadAutonoma() { return comunidadAutonoma; }
    public void setComunidadAutonoma(ComunidadAutonomaEntity ca) { this.comunidadAutonoma = ca; }
}
