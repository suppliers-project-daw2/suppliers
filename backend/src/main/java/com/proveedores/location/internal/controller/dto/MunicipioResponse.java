package com.proveedores.location.internal.controller.dto;

public record MunicipioResponse(
    Integer id,
    String codigo,
    String nombre,
    Integer provinciaId
) {}
