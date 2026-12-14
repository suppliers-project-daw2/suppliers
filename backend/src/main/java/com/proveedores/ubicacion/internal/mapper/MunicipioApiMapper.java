package com.proveedores.ubicacion.internal.mapper;

import com.proveedores.ubicacion.internal.domain.model.Municipio;
import com.proveedores.ubicacion.internal.usecase.dto.MunicipioOperationResult;
import com.proveedores.ubicacion.internal.usecase.dto.MunicipioRequest;
import com.proveedores.ubicacion.internal.usecase.dto.MunicipioResponse;

public class MunicipioApiMapper {

    public static MunicipioResponse toResponse(Municipio municipio) {
        MunicipioResponse response = new MunicipioResponse();
        response.setCodigo(municipio.getCodigo());
        response.setNombre(municipio.getNombre());
        response.setProvinciaCodigo(municipio.getProvinciaCodigo());
        return response;
    }

    public static Municipio toDomain(MunicipioRequest request) {
        Municipio municipio = new Municipio();
        municipio.setCodigo(request.getCodigo());
        municipio.setNombre(request.getNombre());
        municipio.setProvinciaCodigo(request.getProvinciaCodigo());
        return municipio;
    }

    public static MunicipioOperationResult toOperationResult(Municipio municipio) {
        MunicipioOperationResult result = new MunicipioOperationResult();
        result.setSuccess(true);
        result.setMunicipio(municipio);
        result.setMensaje("Municipio procesado correctamente");
        return result;
    }
}