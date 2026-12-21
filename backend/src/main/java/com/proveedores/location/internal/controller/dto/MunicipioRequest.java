package com.proveedores.location.internal.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record MunicipioRequest(
    @NotBlank @Pattern(regexp = "\\d{5}") String codigo,
    @NotBlank String nombre,
    @NotNull @Positive Integer provinciaId
) {}
