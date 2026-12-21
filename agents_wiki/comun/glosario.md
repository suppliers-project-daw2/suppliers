---
type: glossary
description: "Las palabras del proyecto y de su proceso de desarrollo y qué significan."
---

# Glosario

- **Agente**: skill que ejecuta una tarea y transforma una entrada en una salida; en este proyecto son las skills `do-`.
- **Bundle**: carpeta que contiene toda la documentación de la wiki y se trata como una sola unidad de conocimiento.
- **Cliente**: fábrica de muebles que compra materia prima a Maderas del Turia.
- **Frontmatter**: cabecera YAML entre dos líneas `---` al principio de una página; lleva `type`, `description` y `tags`.
- **OKF**: Open Knowledge Format, el formato de la wiki: markdown con frontmatter y un `index.md` en la raíz del bundle.
- **Pedido**: operación de venta de materia prima; su ciclo de vida tiene siete estados y el stock se descuenta al recibir el primer pago.
- **Plan**: documento de trabajo que prepara algo que se hará después; vive en `agents_plans/` (o como `plan_*.md` en la raíz del worktree) y no forma parte de la wiki.
- **Skill**: carpeta con un `SKILL.md` y ficheros de apoyo que el agente carga cuando la necesita.
- **Steering**: reglas y contexto globales del proyecto en `.kiro/steering/`; `backend.md` y `frontend.md` son la fuente de verdad de sus convenciones.
- **Stock real restrictivo**: el stock que se muestra es el que existe físicamente; no se vende lo que no hay.
- **Subagente**: agente que una skill lanza con un prompt propio para revisar, verificar o depurar sin cargar el contexto principal.
- **Tema**: carpeta de la wiki sobre un asunto amplio, con un `TEMA.md` como única entrada y páginas internas `noindex`.
- **Trabajador**: empleado de Maderas del Turia que gestiona almacén, ventas, contabilidad y transporte.
- **Wiki**: la documentación viva del proyecto en `agents_wiki/`, escrita en OKF.
