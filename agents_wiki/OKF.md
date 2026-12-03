---
type: esquema
description: "Lo que se usa de Open Knowledge Format (OKF) 0.3 en esta wiki."
---

# OKF

Esta wiki usa OKF 0.3. Es markdown con frontmatter YAML y un único `index.md` en la raíz del bundle; no necesita ninguna herramienta especial para leerse.

## Bundle

`agents_wiki/` es el bundle: delimita la documentación y se puede copiar o mover como una unidad. Lo que está fuera (código, `AGENTS.md`, planes) no es documentación de la wiki.

## index.md

`index.md` es un nombre reservado: no es una página de contenido, sino la lista de lo que hay en el bundle con la `description` de cada página. Solo existe en la raíz y lleva `okf_version`, `title` y `description`; las carpetas de tema no tienen `index.md`.

## Frontmatter

- `type`: obligatorio; dice qué clase de documento es.
- `description`: una frase que resume la página; es la que se copia en el índice.
- `tags`: aquí solo se usa `noindex` para las páginas internas de un tema.

## Tipos

| Tipo | Qué contiene | Cuándo se busca |
|------|--------------|-----------------|
| `intencion` | Qué hace la aplicación, para quién y por qué. | Dudas de producto o dominio. |
| `tecnico` | Cómo está hecho o cómo se trabaja. | Antes de tocar código, compilar, desplegar o commitear. |
| `decision` | Decisiones y alternativas descartadas. | Antes de proponer un cambio. |
| `glossary` | Las palabras del proyecto y qué significan. | Ante una palabra del dominio. |
| `tema` | La entrada de un tema; solo la lleva un `TEMA.md`. | Para trabajar en un asunto amplio. |
| `esquema` | Las reglas de la propia documentación. | Para leer o escribir la wiki. |

## Temas

Un tema es una carpeta con un `TEMA.md` como única entrada y páginas internas con `tags: [noindex]`. No contiene otros temas. Sus decisiones van en su propio `ADR.md`.

## Reglas de oro

- La wiki cuenta solo cómo es el proyecto ahora y por qué; el histórico está en Git.
- Manda el código: si una página lo contradice, se corrige la página.
- Lo que no se puede comprobar en el código no se afirma.
