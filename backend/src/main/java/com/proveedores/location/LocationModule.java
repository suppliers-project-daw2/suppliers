package com.proveedores.location;

import com.proveedores.location.dto.ComunidadAutonomaSummary;
import com.proveedores.location.internal.controller.dto.ProvinciaResponse;
import java.util.List;
import java.util.Optional;

public interface LocationModule {
    List<ComunidadAutonomaSummary> getComunidadesAutonomas();
    Optional<ComunidadAutonomaSummary> findComunidadByCodigo(String codigo);
    Optional<ComunidadAutonomaSummary> findComunidadById(Integer id);
    List<ProvinciaResponse> getProvincias();
}