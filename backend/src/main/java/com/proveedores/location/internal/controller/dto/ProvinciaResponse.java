package com.proveedores.location.internal.controller.dto;

public record ProvinciaResponse(
    Integer id,
    String codigo,
    String nombre,
    Integer comunidadAutonomaId
) {}
