package com.proveedores.location.internal.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proveedores.location.internal.application.usecase.comunidadautonoma.ActualizarComunidadAutonomaUseCase;
import com.proveedores.location.internal.application.usecase.comunidadautonoma.BorrarComunidadAutonomaUseCase;
import com.proveedores.location.internal.application.usecase.comunidadautonoma.CrearComunidadAutonomaUseCase;
import com.proveedores.location.internal.application.usecase.comunidadautonoma.ObtenerComunidadAutonomaUseCase;
import com.proveedores.location.internal.controller.dto.ComunidadAutonomaRequest;
import com.proveedores.location.internal.controller.dto.ComunidadAutonomaResponse;
import com.proveedores.location.internal.controller.dto.ComunidadAutonomaUpdateRequest;
import com.proveedores.location.internal.domain.model.ComunidadAutonoma;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/comunidades-autonomas")
public class ComunidadAutonomaController {

    private final ObtenerComunidadAutonomaUseCase obtener;
    private final CrearComunidadAutonomaUseCase crear;
    private final ActualizarComunidadAutonomaUseCase actualizar;
    private final BorrarComunidadAutonomaUseCase borrar;

    public ComunidadAutonomaController(ObtenerComunidadAutonomaUseCase obtener,
                                       CrearComunidadAutonomaUseCase crear,
                                       ActualizarComunidadAutonomaUseCase actualizar,
                                       BorrarComunidadAutonomaUseCase borrar) {
        this.obtener = obtener;
        this.crear = crear;
        this.actualizar = actualizar;
        this.borrar = borrar;
    }

    @GetMapping
    public ResponseEntity<List<ComunidadAutonomaResponse>> findAll() {
        List<ComunidadAutonomaResponse> res = obtener.execute().stream()
                .map(this::toResponse)
                .toList();
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<ComunidadAutonomaResponse> findByCodigo(@PathVariable String codigo) {
        return ResponseEntity.of(obtener.executePorCodigo(codigo).map(this::toResponse));
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ComunidadAutonomaResponse> findById(@PathVariable Integer id) {
        return ResponseEntity.of(obtener.executePorId(id).map(this::toResponse));
    }

    @PostMapping
    public ResponseEntity<ComunidadAutonomaResponse> create(@Valid @RequestBody ComunidadAutonomaRequest request) {
        ComunidadAutonoma c = crear.execute(request.codigo(), request.nombre());
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(c));
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<ComunidadAutonomaResponse> update(@PathVariable String codigo,
                                                            @Valid @RequestBody ComunidadAutonomaUpdateRequest request) {
        return ResponseEntity.ok(toResponse(actualizar.execute(codigo, request.nombre())));
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> delete(@PathVariable String codigo) {
        borrar.execute(codigo);
        return ResponseEntity.noContent().build();
    }

    private ComunidadAutonomaResponse toResponse(ComunidadAutonoma c) {
        return new ComunidadAutonomaResponse(c.getId(), c.getCodigo(), c.getNombre());
    }
}
