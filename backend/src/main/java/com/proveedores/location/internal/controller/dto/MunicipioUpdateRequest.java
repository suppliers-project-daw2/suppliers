package com.proveedores.location.internal.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MunicipioUpdateRequest(
    @NotBlank @Size(max = 100) String nombre
) {}