---
type: tecnico
description: "Listado de municipios con componente señalado y enlaces a provincias"
---
# Municipios

Componente de frontend básico para el listado de municipios.

## Detalles

- Utiliza señales de Angular para la gestión del estado
- El componente `MunicipioListadoComponent` muestra un listado de municipios con su código y nombre
- Los datos están hardcodeados para prototipado inicial
- Incluye enlaces de navegación a la página de provincias

## Rutas

- `/municipio` - Ruta principal del listado de municipios

## Decisiones de diseño

- Patrón de componente señalado (signal-based) para Reactividad
- Estilo consistente con el componente `ProvinciaListado`
- Importaciones mínimas: `RouterLink` y la interfaz `Municipio`
