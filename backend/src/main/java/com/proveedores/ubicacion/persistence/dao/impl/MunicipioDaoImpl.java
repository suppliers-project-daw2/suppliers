package com.proveedores.ubicacion.persistence.dao.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.proveedores.ubicacion.domain.model.Municipio;
import com.proveedores.ubicacion.persistence.dao.MunicipioDao;


@Repository
public class MunicipioDaoImpl implements MunicipioDao {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Municipio> rowMapper = (rs, rowNum) -> new Municipio(
            rs.getString("codigo"),
            rs.getString("nombre"),
            rs.getString("provincia_codigo")
    );


    public MunicipioDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Municipio> findAll() {
        String sql = "SELECT codigo, nombre, provincia_codigo FROM municipio ORDER BY codigo ASC";
        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Municipio findByCodigo(String codigo) {
        String sql = "SELECT codigo, nombre, provincia_codigo FROM municipio WHERE codigo = ?";
        List<Municipio> results = jdbcTemplate.query(sql, rowMapper, codigo);
        return results.stream().findFirst().orElse(null);
    }

    @Override
    public Municipio save(Municipio m) {
        String sql = "INSERT INTO municipio (codigo, nombre, provincia_codigo) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, m.getCodigo(), m.getNombre(), m.getProvinciaCodigo());
        return m;
    }

    @Override
    public void deleteByCodigo(String codigo) {
        String sql = "DELETE FROM municipio WHERE codigo = ?";
        jdbcTemplate.update(sql, codigo);
    }
}