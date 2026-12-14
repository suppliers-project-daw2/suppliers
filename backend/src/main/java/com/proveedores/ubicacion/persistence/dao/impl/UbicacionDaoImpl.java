package com.proveedores.ubicacion.persistence.dao.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.proveedores.ubicacion.domain.model.Ubicacion;
import com.proveedores.ubicacion.persistence.dao.UbicacionDao;


@Repository
public class UbicacionDaoImpl implements UbicacionDao {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Ubicacion> rowMapper = (rs, rowNum) -> new Ubicacion(
            rs.getString("codigo"),
            rs.getString("nombre"),
            rs.getString("tipo"),
            rs.getString("codigo_padre")
    );


    public UbicacionDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Ubicacion> findAll() {
        String sql = "SELECT codigo, nombre, tipo, codigo_padre FROM ubicacion ORDER BY codigo ASC";
        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Ubicacion findByCodigo(String codigo) {
        String sql = "SELECT codigo, nombre, tipo, codigo_padre FROM ubicacion WHERE codigo = ?";
        List<Ubicacion> results = jdbcTemplate.query(sql, rowMapper, codigo);
        return results.stream().findFirst().orElse(null);
    }

    @Override
    public Ubicacion save(Ubicacion ubicacion) {
        String sql = "INSERT INTO ubicacion (codigo, nombre, tipo, codigo_padre) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, ubicacion.getCodigo(), ubicacion.getNombre(), ubicacion.getTipo(), ubicacion.getCodigoPadre());
        return ubicacion;
    }

    @Override
    public void deleteByCodigo(String codigo) {
        String sql = "DELETE FROM ubicacion WHERE codigo = ?";
        jdbcTemplate.update(sql, codigo);
    }
}