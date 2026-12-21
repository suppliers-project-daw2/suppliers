---
type: intencion
description: "Qué hace Proveedores, para quién y cuáles son sus reglas de negocio."
---

# Producto

Proveedores (Maderas del Turia) es una aplicación web para gestionar un almacén real de materias primas (tableros, herrajes, barnices y tornillería) que vende a fábricas de muebles. El stock es real y restrictivo: no se vende lo que no existe.

## Usuarios

- **Cliente**: fábrica de muebles que consulta el catálogo, se registra con CIF, IBAN, dirección normalizada del INE y contraseña, compra y descarga facturas y albaranes.
- **Trabajador**: empleado de Maderas del Turia que gestiona almacén, confirma pagos, prepara pedidos, contrata transporte y concilia la contabilidad.

## Ciclo del pedido

El pedido pasa por `PENDIENTE_DE_PAGO`, `RECIBIDO`, `PENDIENTE_DEL_SEGUNDO_PAGO`, `PREPARADO`, `ENVIADO`, `ENTREGADO` y `CANCELADO`. El stock se descuenta cuando el pedido pasa a `RECIBIDO`, al llegar el primer pago (50 % o 100 %); la factura se emite al confirmar el pedido y el albarán, al enviarlo.

## Alcance

La aplicación forma parte de un ecosistema de cinco aplicaciones que se comunican por RabbitMQ (Tienda, Fábrica, Proveedores, Transporte y Banco) y expone una API REST con `X-API-Key` para integraciones. El detalle funcional está en `README.md`; la arquitectura, en esta wiki ([Backend](../backend.md), [Frontend](../frontend.md)).

El repositorio ya tiene implementado el módulo de ubicación (comunidad autónoma, provincia y municipio), con CRUD completo en backend y frontend. La arquitectura y las convenciones están en esta wiki: [Backend](../backend.md), [Frontend](../frontend.md) y [Decisiones](ADR.md).
