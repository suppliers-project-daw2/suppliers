package com.proveedores.ubicacion.persistence.dao.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.proveedores.ubicacion.domain.model.ComunidadAutonoma;
import com.proveedores.ubicacion.persistence.dao.ComunidadAutonomaDao;


@Repository
public class ComunidadAutonomaDaoImpl implements ComunidadAutonomaDao {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<ComunidadAutonoma> rowMapper = (rs, rowNum) -> new ComunidadAutonoma(
            rs.getString("codigo"),
            rs.getString("nombre")
    );


    public ComunidadAutonomaDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<ComunidadAutonoma> findAll() {
        String sql = "SELECT codigo, nombre FROM comunidad_autonoma ORDER BY codigo ASC";
        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public ComunidadAutonoma findByCodigo(String codigo) {
        String sql = "SELECT codigo, nombre FROM comunidad_autonoma WHERE codigo = ?";
        List<ComunidadAutonoma> results = jdbcTemplate.query(sql, rowMapper, codigo);
        return results.stream().findFirst().orElse(null);
    }

    @Override
    public ComunidadAutonoma save(ComunidadAutonoma c) {
        String sql = "INSERT INTO comunidad_autonoma (codigo, nombre) VALUES (?, ?)";
        jdbcTemplate.update(sql, c.getCodigo(), c.getNombre());
        return c;
    }

    @Override
    public void deleteByCodigo(String codigo) {
        String sql = "DELETE FROM comunidad_autonoma WHERE codigo = ?";
        jdbcTemplate.update(sql, codigo);
    }
}