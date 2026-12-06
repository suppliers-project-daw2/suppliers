# product.md — Contexto de producto

Contexto básico de producto para las skills del proyecto. Las reglas técnicas detalladas están en `tech.md`, `structure.md`, `backend.md` y `frontend.md`.

## 1. Producto

**Proveedores (Maderas del Turia)** es una aplicación web B2B para la gestión integral de un proveedor de materias primas del sector del mueble (tableros, herrajes, barnices, tornillería). Vende a fábricas de muebles con **stock real restrictivo**: no se puede vender lo que no hay físicamente en el almacén de Quart de Poblet (Valencia).

Proyecto desarrollado con Angular y Spring Boot.

## 2. Ecosistema

La aplicación forma parte de un ecosistema de 5 aplicaciones independientes que simulan la cadena de suministro comercial del mueble y se comunican por **RabbitMQ**:

- **Tienda**: vende muebles a particulares sin stock previo.
- **Fábrica**: produce muebles bajo pedido y compra materia prima a Proveedores.
- **Proveedores (Maderas del Turia)**: administra el almacén real y vende materias primas a las fábricas. *(este repositorio)*
- **Transporte (Transportes Levante)**: realiza los envíos físicos entre empresas.
- **Banco (Banco Mislata)**: gestiona cuentas, cobros y transferencias.
- **Pasarela VISA**: entorno simulado por el profesorado para cobros con tarjeta en la tienda.

## 3. Usuarios y necesidades

### Cliente (fábrica de muebles)

- Consulta el catálogo público con stock y precios con IVA **sin registro previo**.
- Se registra con CIF, IBAN, dirección de entrega normalizada del INE y contraseña.
- Añade artículos al carrito y tramita pedidos con pago único o en **2 plazos del 50 %**.
- Puede consultar el catálogo y crear/cancelar pedidos por API con la cabecera `X-API-Key`.
- Descarga facturas emitidas y albaranes de envío en PDF.

### Trabajador (Maderas del Turia)

- Accede con credenciales iniciales `admin` / `admin`.
- Gestiona el almacén: materiales, bultos (medidas/pesos), categorías y entradas de material.
- Opera las ventas: confirma transferencias, marca pedidos preparados y contrata transporte.
- Consulta el desglose del IVA trimestral y concilia el saldo teórico en el banco.

## 4. Capacidades principales

- **Catálogo y almacén** con stock real restrictivo y precios con IVA.
- **Carrito y pedidos** con pago único o fraccionado en dos plazos.
- **Ciclo de vida del pedido** con estados estrictamente definidos.
- **Facturación y albaranes** en PDF.
- **Contabilidad**: IVA trimestral y conciliación bancaria.
- **Integración** por API REST (`X-API-Key`) y mensajería RabbitMQ.
- **Dos zonas separadas** en la interfaz: Zona de Clientes y Panel de Trabajador.

## 5. Ciclo de vida del pedido

El pedido es la entidad central y solo admite estas transiciones:

```text
PENDIENTE_DE_PAGO ──► CANCELADO            (solo sin confirmar)
PENDIENTE_DE_PAGO ──► RECIBIDO             (llega el 1.er pago: 50 % o 100 %)
RECIBIDO ──► PENDIENTE_DEL_SEGUNDO_PAGO    (falta el 50 % restante)
RECIBIDO ──► PREPARADO                     (pagado al 100 %)
PENDIENTE_DEL_SEGUNDO_PAGO ──► PREPARADO   (llega el 2.º pago)
PREPARADO ──► ENVIADO                      (recogida del transportista)
ENVIADO ──► ENTREGADO                      (entrega en la fábrica cliente)
```

Reglas de producto asociadas:

- El **stock solo se descuenta** cuando el pedido pasa a `RECIBIDO`; nunca al crearlo.
- `CANCELADO` solo es posible desde `PENDIENTE_DE_PAGO` y sin confirmar.
- La factura se emite al confirmar el pedido; el albarán, al enviarlo.
- Cualquier transición fuera de las anteriores está prohibida.

## 6. Modelo de dominio (resumen)

- **Clientes y usuarios**: `Cliente` (CIF, `apiKey`), `Trabajador`.
- **Catálogo y almacén**: `Material`, `Categoria`, `CategoriaMaterial`, `EntradaMaterial`, `Foto`, `Bulto`.
- **Ventas y carrito**: `Carrito`, `LineaCarrito`, `Pedido`, `LineaPedido`, `Pago`.
- **Logística y compras**: `Compra`, `Expedicion`, `PagoCompra`, `FacturaRecibida`, `PagoFactura`.
- **Configuración y ubicaciones INE**: `Configuracion`, `ComunidadAutonoma`, `Provincia`, `Municipio`.

## 7. Integraciones de negocio

- **Escucha RabbitMQ**: `comercio.transferencia.recibida.{CIF}` (pagos del Banco), `comercio.pedido.estado.{CIF}` y `comercio.factura.emitida.{CIF}` (Transporte).
- **Publica RabbitMQ**: `comercio.pedido.estado.{CIFfabrica}` y `comercio.factura.emitida.{CIFfabrica}` (Fábrica).
- **API REST**: `GET /api/materiales`, `POST /api/pedidos`, `POST /api/pedidos/{numero}/cancelacion`, con `X-API-Key`.

## 8. Límites de alcance

- La fuente de verdad es siempre el **código**, no las specs históricas de `.kiro/specs/`.
- El frontend **no** calcula reglas de negocio (IVA, totales, estados, stock): las decide el backend.
- Las credenciales, claves API, contraseñas e IBAN completos no se exponen ni se guardan en el cliente.
- La infraestructura de contenedores y despliegue de producción vive en el repositorio independiente `proveedores-devops`.

## 9. Criterios de éxito

- Flujos críticos (catálogo, registro, carrito, pedido, pago, envío, entrega) cubiertos por tests de API y E2E.
- Reglas de stock y de estados del pedido verificadas en el dominio y con tests.
- Interfaz usable y accesible en las dos zonas, sin mezclar responsabilidades.