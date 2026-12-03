---
type: esquema
description: "Cómo se escribe y mantiene la wiki del proyecto."
---

# Cómo se escribe la wiki

- Nombres en minúsculas con `-` entre palabras, salvo siglas como `ADR.md`. `index.md` es para el índice y `TEMA.md` para la entrada de un tema.
- Todas las páginas Markdown llevan frontmatter; los `index.md` no llevan, salvo el de la raíz.
- Sin `title`: el nombre de la página es su `# Título` y es el texto de su enlace en el índice.
- La `description` es la misma frase que acompaña a la página en el índice; si cambia una, se cambia la otra.
- Se reescribe lo que cambia, sin dejar histórico.
- No se copian listas que ya están en el código; se dice dónde consultarlas.
- Una decisión nueva va a su fichero de decisiones y la regla que sale de ella se escribe también en la página que la aplica.
- Al crear, mover o borrar una página, o cambiar su `description`, se actualiza `index.md`.

## Temas

- Un tema es una carpeta con un `TEMA.md` (`type: tema`) como única entrada.
- Sus demás páginas llevan `tags: [noindex]` y el `type` que les toque.
- No contiene otros temas: ningún `TEMA.md` en subcarpetas.
- Subcarpetas opcionales: `templates/`, `examples/`, `references/`, `subagentes/`, `scripts/` y `assets/`.
