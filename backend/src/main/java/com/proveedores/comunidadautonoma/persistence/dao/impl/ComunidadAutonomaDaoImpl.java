package com.proveedores.comunidadautonoma.persistence.dao.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.proveedores.comunidadautonoma.domain.model.ComunidadAutonoma;
import com.proveedores.comunidadautonoma.persistence.dao.ComunidadAutonomaDao;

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
    public Optional<ComunidadAutonoma> findByCodigo(String codigo) {
        String sql = "SELECT codigo, nombre FROM comunidad_autonoma WHERE codigo = ?";
        List<ComunidadAutonoma> results = jdbcTemplate.query(sql, rowMapper, codigo);
        return results.stream().findFirst();
    }

    @Override
    public ComunidadAutonoma insert(ComunidadAutonoma comunidadAutonoma) {
        String sql = "INSERT INTO comunidad_autonoma (codigo, nombre) VALUES (?, ?)";
        jdbcTemplate.update(sql, comunidadAutonoma.getCodigo(), comunidadAutonoma.getNombre());
        return comunidadAutonoma;
    }

    @Override
    public ComunidadAutonoma update(ComunidadAutonoma comunidadAutonoma) {
        String sql = "UPDATE comunidad_autonoma SET nombre = ? WHERE codigo = ?";
        jdbcTemplate.update(sql, comunidadAutonoma.getNombre(), comunidadAutonoma.getCodigo());
        return comunidadAutonoma;
    }

    @Override
    public void deleteByCodigo(String codigo) {
        String sql = "DELETE FROM comunidad_autonoma WHERE codigo = ?";
        jdbcTemplate.update(sql, codigo);
    }
}