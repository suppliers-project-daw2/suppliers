package com.proveedores.ubicacion.internal.usecase.dto;

public class MunicipioOperationResult {
    private boolean success;
    private Municipio municipio;
    private String mensaje;

    public MunicipioOperationResult() {}

    public MunicipioOperationResult(boolean success, Municipio municipio, String mensaje) {
        this.success = success;
        this.municipio = municipio;
        this.mensaje = mensaje;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public Municipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(Municipio municipio) {
        this.municipio = municipio;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}