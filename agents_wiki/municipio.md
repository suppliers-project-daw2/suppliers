---
type: tecnico
description: "Módulo de municipios del frontend: listado por provincia, formulario y ficha."
---

# Municipios

Módulo del frontend para consultar y gestionar municipios contra la API del backend.

## Piezas

- `features/municipio/paginas/municipio-listado`: tarjetas de los municipios de una provincia
  (`?provinciaId`), con acciones de editar y borrar.
- `features/municipio/paginas/municipio-formulario`: alta y edición (`formulario/:codigoMunicipio`);
  en edición solo se puede cambiar el nombre.
- `features/municipio/componentes/municipio-ficha`: ficha de detalle de la ruta `:codigo`.
- `features/municipio/paginas/municipio.routes.ts`: rutas de la feature.
- `api/municipio/municipio-api.ts`: servicio HTTP del backend (`/api/municipios`).

## Rutas

- `/municipios` - listado; acepta `?provinciaId=<id>`.
- `/municipios/formulario` - crear.
- `/municipios/formulario/:codigoMunicipio` - editar.
- `/municipios/:codigo` - ficha.

## Detalles

- El código INE es de 5 dígitos (2 de provincia + 3 de municipio) y se trata como `String`.
- La provincia se elige de `ProvinciaApi.listarTodos()`; en edición queda bloqueada.
- Sigue los patrones generales del [Frontend](frontend.md).
