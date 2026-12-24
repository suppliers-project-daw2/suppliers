# Plan de Tareas - Issue 1 (DTOs Backend)

- [✅] **Crear `ComunidadAutonomaRequest`**: DTO en `backend/src/main/java/com/proveedores/location/internal/controller/dto/ComunidadAutonomaRequest.java` con validaciones `@NotBlank` para `codigo` (2 dígitos) y `nombre` para peticiones `POST`.
- [✅] **Crear `ComunidadAutonomaUpdateRequest`**: DTO en `backend/src/main/java/com/proveedores/location/internal/controller/dto/ComunidadAutonomaUpdateRequest.java` con solo el campo `nombre` (excluyendo el `codigo` INE inmutable para peticiones `PUT`).
- [✅] **Verificar `ComunidadAutonomaResponse`**: DTO de salida en `backend/src/main/java/com/proveedores/location/internal/controller/dto/ComunidadAutonomaResponse.java`.
- [✅] **Refactorizar `ComunidadAutonomaController`**: Vincular `ComunidadAutonomaRequest` en `@PostMapping` y `ComunidadAutonomaUpdateRequest` en `@PutMapping`. 
