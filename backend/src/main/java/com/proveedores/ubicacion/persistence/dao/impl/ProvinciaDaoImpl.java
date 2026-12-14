package com.proveedores.ubicacion.persistence.dao.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.proveedores.ubicacion.domain.model.Provincia;
import com.proveedores.ubicacion.persistence.dao.ProvinciaDao;


@Repository
public class ProvinciaDaoImpl implements ProvinciaDao {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Provincia> rowMapper = (rs, rowNum) -> new Provincia(
            rs.getString("codigo"),
            rs.getString("nombre"),
            rs.getString("comunidad_autonoma_codigo")
    );


    public ProvinciaDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Provincia> findAll() {
        String sql = "SELECT codigo, nombre, comunidad_autonoma_codigo FROM provincia ORDER BY codigo ASC";
        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Provincia findByCodigo(String codigo) {
        String sql = "SELECT codigo, nombre, comunidad_autonoma_codigo FROM provincia WHERE codigo = ?";
        List<Provincia> results = jdbcTemplate.query(sql, rowMapper, codigo);
        return results.stream().findFirst().orElse(null);
    }

    @Override
    public Provincia save(Provincia c) {
        String sql = "INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, c.getCodigo(), c.getNombre(), c.getComunidadAutonomaCodigo());
        return c;
    }

    @Override
    public void deleteByCodigo(String codigo) {
        String sql = "DELETE FROM provincia WHERE codigo = ?";
        jdbcTemplate.update(sql, codigo);
    }
}