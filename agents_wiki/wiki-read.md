---
type: esquema
description: "Cómo se lee la wiki del proyecto."
---

# Cómo se lee la wiki

1. Empieza por `index.md` y elige con la `description` qué página abrir.
2. El `type` dice qué clase de cosa cuenta cada página y ayuda a saber dónde buscar.
3. Lo que dice la wiki está vigente; si contradice al código, manda el código.
4. Lo que no está en la wiki se busca en el código.
5. Antes de trabajar en un tema, lee su `TEMA.md` entero y las páginas que enlaza.

## Búsquedas

Desde la raíz del repositorio:

```bash
# Decisiones
grep -rl --include=*.md "^type: decision" agents_wiki/

# Páginas técnicas con su description
grep -rl --include=*.md "^type: tecnico" agents_wiki/ | xargs grep -H "^description:"

# Número de páginas por tipo
grep -rh --include=*.md -m1 "^type:" agents_wiki/ | sort | uniq -c
```
