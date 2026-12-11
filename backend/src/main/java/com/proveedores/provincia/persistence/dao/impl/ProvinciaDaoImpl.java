package com.proveedores.provincia.persistence.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.proveedores.provincia.domain.model.Provincia;
import com.proveedores.provincia.persistence.dao.ProvinciaDao;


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
    public Optional<Provincia> findByCodigo(String codigo) {
        String sql = "SELECT codigo, nombre, comunidad_autonoma_codigo FROM provincia WHERE codigo = ?";
        List<Provincia> results = jdbcTemplate.query(sql, rowMapper, codigo);
        return results.stream().findFirst();
    }

    @Override
    public Provincia insert(Provincia provincia) {
        String sql = "INSERT INTO provincia (codigo, nombre, comunidad_autonoma_codigo) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, provincia.getCodigo(), provincia.getNombre(), provincia.getComunidadAutonomaCodigo());
        return provincia;
    }

    @Override
    public Provincia update(Provincia provincia) {
        String sql = "UPDATE provincia SET nombre = ?, comunidad_autonoma_codigo = ? WHERE codigo = ?";
        jdbcTemplate.update(sql, provincia.getNombre(), provincia.getComunidadAutonomaCodigo(), provincia.getCodigo());
        return provincia;
    }

    @Override
    public void deleteByCodigo(String codigo) {
        String sql = "DELETE FROM provincia WHERE codigo = ?";
        jdbcTemplate.update(sql, codigo);
    }
}