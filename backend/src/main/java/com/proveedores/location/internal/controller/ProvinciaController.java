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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.proveedores.location.internal.application.usecase.provincia.ActualizarProvinciaUseCase;
import com.proveedores.location.internal.application.usecase.provincia.BorrarProvinciaUseCase;
import com.proveedores.location.internal.application.usecase.provincia.CrearProvinciaUseCase;
import com.proveedores.location.internal.application.usecase.provincia.ObtenerProvinciaUseCase;
import com.proveedores.location.internal.controller.dto.ProvinciaRequest;
import com.proveedores.location.internal.controller.dto.ProvinciaResponse;
import com.proveedores.location.internal.controller.dto.ProvinciaUpdateRequest;
import com.proveedores.location.internal.domain.model.Provincia;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/provincias")
public class ProvinciaController {

    private final ObtenerProvinciaUseCase obtener;
    private final CrearProvinciaUseCase crear;
    private final ActualizarProvinciaUseCase actualizar;
    private final BorrarProvinciaUseCase borrar;

    public ProvinciaController(ObtenerProvinciaUseCase obtener,
                               CrearProvinciaUseCase crear,
                               ActualizarProvinciaUseCase actualizar,
                               BorrarProvinciaUseCase borrar) {
        this.obtener = obtener;
        this.crear = crear;
        this.actualizar = actualizar;
        this.borrar = borrar;
    }

    @GetMapping
    public ResponseEntity<List<ProvinciaResponse>> findByComunidad(
            @RequestParam(required = false) Integer comunidadAutonomaId) {
        List<Provincia> provincias = comunidadAutonomaId == null
                ? obtener.execute()
                : obtener.executePorComunidad(comunidadAutonomaId);

        return ResponseEntity.ok(provincias.stream().map(this::toResponse).toList());
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<ProvinciaResponse> findByCodigo(@PathVariable String codigo) {
        return ResponseEntity.of(obtener.executePorCodigo(codigo).map(this::toResponse));
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<ProvinciaResponse> findById(@PathVariable Integer id) {
        return ResponseEntity.of(obtener.executePorId(id).map(this::toResponse));
    }

    @PostMapping
    public ResponseEntity<ProvinciaResponse> create(@Valid @RequestBody ProvinciaRequest request) {
        Provincia p = crear.execute(request.codigo(), request.nombre(), request.comunidadAutonomaId());
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(p));
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<ProvinciaResponse> update(@PathVariable String codigo,
                                                    @Valid @RequestBody ProvinciaUpdateRequest request) {
        return ResponseEntity.ok(toResponse(
                actualizar.execute(codigo, request.nombre(), request.comunidadAutonomaId())));
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> delete(@PathVariable String codigo) {
        borrar.execute(codigo);
        return ResponseEntity.noContent().build();
    }

    private ProvinciaResponse toResponse(Provincia p) {
        return new ProvinciaResponse(p.getId(), p.getCodigo(), p.getNombre(), p.getComunidadAutonomaId());
    }
}
