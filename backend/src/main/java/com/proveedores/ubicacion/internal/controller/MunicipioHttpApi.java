package com.proveedores.ubicacion.internal.controller;

import com.proveedores.ubicacion.internal.domain.model.Municipio;
import com.proveedores.ubicacion.internal.usecase.dto.MunicipioOperationResult;
import com.proveedores.ubicacion.internal.usecase.dto.MunicipioRequest;
import com.proveedores.ubicacion.internal.usecase.dto.MunicipioResponse;
import com.proveedores.ubicacion.internal.application.UbicacionModuleInt;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/internal/municipio")
public class MunicipioHttpApi {

    private final UbicacionModuleInt service;

    public MunicipioHttpApi(UbicacionModuleInt service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<MunicipioResponse>> listar() {
        return ResponseEntity.ok().body(
            service.listarTodosMunicipios().stream()
                .map(m -> new MunicipioResponse(m.getCodigo(), m.getNombre(), m.getProvinciaCodigo()))
                .toList()
        );
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<MunicipioResponse> obtener(@PathVariable String codigo) {
        Municipio m = service.obtenerMunicipio(codigo);
        return ResponseEntity.ok().body(
            new MunicipioResponse(m.getCodigo(), m.getNombre(), m.getProvinciaCodigo())
        );
    }

    @PostMapping
    public ResponseEntity<MunicipioOperationResult> crear(@RequestBody MunicipioRequest request) {
        Municipio m = new Municipio(request.getCodigo(), request.getNombre(), request.getProvinciaCodigo());
        Municipio creado = service.crearMunicipio(m);
        return ResponseEntity.ok().body(
            MunicipioApiMapper.toOperationResult(creado)
        );
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<MunicipioOperationResult> actualizar(@PathVariable String codigo, @RequestBody MunicipioRequest request) {
        Municipio m = new Municipio(request.getCodigo(), request.getNombre(), request.getProvinciaCodigo());
        Municipio actualizado = service.actualizarMunicipio(codigo, m);
        return ResponseEntity.ok().body(
            MunicipioApiMapper.toOperationResult(actualizado)
        );
    }

    @DeleteMapping("/{codigo}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String codigo) {
        service.eliminarMunicipio(codigo);
    }
}