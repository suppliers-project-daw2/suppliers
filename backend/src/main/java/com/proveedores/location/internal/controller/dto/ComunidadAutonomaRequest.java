package com.proveedores.location.internal.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ComunidadAutonomaRequest(
    @NotBlank(message = "El código no puede estar vacío")
    @Pattern(regexp = "\\d{2}", message = "El código debe tener 2 dígitos")
    String codigo,

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
    String nombre
) {}