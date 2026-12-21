---
type: tecnico
description: "Listado de municipios conectados al backend por provincia"
---

# Municipios

Componente de frontend que muestra los municipios de una provincia mediante conexión con el backend.

## Detalles

- Utiliza señales de Angular para la gestión del estado
- El componente consulta el backend en `/api/municipios?provinciaId=` para obtener los municipios de cada provincia
- Los datos vienen del backend mediante `MunicipioService` y `MunicipioController`
- Se muestra el listado de municipios asociados a una provincia seleccionada
- También se integra en el ficha de provincia (`provincia-ficha`) para mostrar sus municipios

## Rutas

- `/provincias` - Listado de provincias con municipios al hacer clic
- `/provincias/:codigo` - Ficha de provincia con sus municipios

## Decisiones de diseño

- Patrón de componente señalado (signal-based) para Reactividad
- Conexión con endpoints existentes del backend en lugar de datos hardcodeados
- Estilo consistente con el componente `ProvinciaListado`
- Importaciones mínimas: `RouterLink`, `ProvinciaApi`, `MunicipioApi` y las interfaces `Provincia`/`Municipio`