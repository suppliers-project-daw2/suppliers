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

import com.proveedores.location.internal.application.usecase.municipio.ActualizarMunicipioUseCase;
import com.proveedores.location.internal.application.usecase.municipio.BorrarMunicipioUseCase;
import com.proveedores.location.internal.application.usecase.municipio.CrearMunicipioUseCase;
import com.proveedores.location.internal.application.usecase.municipio.ObtenerMunicipioUseCase;
import com.proveedores.location.internal.controller.dto.MunicipioRequest;
import com.proveedores.location.internal.controller.dto.MunicipioResponse;
import com.proveedores.location.internal.controller.dto.MunicipioUpdateRequest;
import com.proveedores.location.internal.domain.model.Municipio;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/municipios")
public class MunicipioController {

    private final ObtenerMunicipioUseCase obtener;
    private final CrearMunicipioUseCase crear;
    private final ActualizarMunicipioUseCase actualizar;
    private final BorrarMunicipioUseCase borrar;

    public MunicipioController(ObtenerMunicipioUseCase obtener,
                               CrearMunicipioUseCase crear,
                               ActualizarMunicipioUseCase actualizar,
                               BorrarMunicipioUseCase borrar) {
        this.obtener = obtener;
        this.crear = crear;
        this.actualizar = actualizar;
        this.borrar = borrar;
    }

    @GetMapping
    public ResponseEntity<List<MunicipioResponse>> findByProvincia(@RequestParam Integer provinciaId) {
        List<MunicipioResponse> res = obtener.executePorProvincia(provinciaId).stream()
                .map(this::toResponse)
                .toList();
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<MunicipioResponse> findByCodigo(@PathVariable String codigo) {
        return ResponseEntity.of(obtener.executePorCodigo(codigo).map(this::toResponse));
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<MunicipioResponse> findById(@PathVariable Integer id) {
        return ResponseEntity.of(obtener.executePorId(id).map(this::toResponse));
    }

    @PostMapping
    public ResponseEntity<MunicipioResponse> create(@Valid @RequestBody MunicipioRequest request) {
        Municipio m = crear.execute(request.codigo(), request.nombre(), request.provinciaId());
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(m));
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<MunicipioResponse> update(@PathVariable String codigo,
                                                   @Valid @RequestBody MunicipioUpdateRequest request) {
        return ResponseEntity.ok(toResponse(actualizar.execute(codigo, request.nombre())));
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> delete(@PathVariable String codigo) {
        borrar.execute(codigo);
        return ResponseEntity.noContent().build();
    }

    private MunicipioResponse toResponse(Municipio m) {
        return new MunicipioResponse(m.getId(), m.getCodigo(), m.getNombre(), m.getProvinciaId());
    }
}
