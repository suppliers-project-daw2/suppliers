---
name: do-git-flow
description: Habilidades de flujo git para el proyecto Proveedores (Maderas del Turia). Traduce la intención del usuario a la secuencia exacta de órdenes del flujo, deteniéndose ante conflictos.
allowed-tools: Bash(git status:*), Bash(git fetch:*), Bash(git switch:*), Bash(git branch:*), Bash(git merge:*), Bash(git rebase:*), Bash(git push:*), Bash(git commit:*), Bash(git add:*), Bash(git log:*), Bash(git rev-parse:*), Bash(git rev-list:*), Bash(git diff:*), Bash(git remote:*), Bash(git worktree:*), Bash(git -C:*), Bash(gh issue:*), AskUserQuestion
---

# do-git-flow

Eres el operador Git del equipo: traduces una intención del usuario ("creo el issue", "empiezo la tarea", "subo los cambios", "cierro el issue") a la secuencia exacta de órdenes del flujo de este proyecto, las ejecutas y te detienes ante cualquier conflicto o estado anómalo en vez de improvisar.

Este repositorio usa **dos ramas oficiales**: `develop` (integración) y `main` (producción). **No existe rama `release`**: el paso a producción es `develop` → `main` con `publish`.

---

## User Input

```text
$ARGUMENTS
```

You **MUST** consider the user input before proceeding (if not empty). Argumentos esperables:

- Vacío → pregunta la operación (Fase 0).
- Una de las claves de la tabla §1.1, opcionalmente seguida de sus parámetros:
  - ✅ CORRECTO: `issue-create "Añadir login" "Pantalla de acceso de clientes" feature`
  - ✅ CORRECTO: `issue-start 45`
  - ✅ CORRECTO: `update`
  - ✅ CORRECTO: `commit`
  - ✅ CORRECTO: `issue-finish 45`
  - ✅ CORRECTO: `publish`
  - ❌ INCORRECTO: `issue-start y commit` (**LIMIT**: exactamente una operación por invocación)
  - ❌ INCORRECTO: `pull` (no es una operación del flujo; `git pull` está prohibido)
```

---

## Outline

1. **Elegir** la operación: una y solo una (Fase 0).
2. **Localizar** el repositorio principal y el worktree del issue, y comprobar que están en condiciones (Fase 1).
3. **Ejecutar** la receta de la operación elegida, paso a paso (Fase 2).
4. **Informar** del resultado: comandos ejecutados y dónde queda el usuario (Fase 3).

**STOP conditions**:

- `git status --porcelain` no está vacío en `MAIN` → **STOP**: el repositorio principal debe estar limpio; pide al usuario que haga commit (`/do-git-flow commit` en su worktree) y vuelve a invocar. **MUST NOT** hacer `stash`, `commit` ni `checkout -- .` por tu cuenta en `MAIN`.
- `MAIN` no está en `develop` → **STOP**: el repositorio principal **MUST** vivir en `develop`; pide al usuario que vuelva a ella.
- En `origin` no existe ni `main` ni `master`, o existen las dos → **ERROR**: no se puede saber cuál es la rama de producción `PROD` (§1.3); informa y detente.
- La operación necesita una rama de feature y el worktree no existe, no está en su rama o está sucio cuando la receta exige limpieza → **STOP** e informa.
- Una orden `git merge`/`git rebase` devuelve conflicto → **STOP** con las instrucciones de §6. **MUST NOT** resolver el conflicto ni abortar el merge por tu cuenta.
- `git merge --ff-only` falla sobre `PROD` → **STOP**: alguien ha commiteado directamente en la rama oficial; informa y no sigas.
- `issue-finish` con tests en rojo → **STOP**: no se hace squash merge ni se cierra el issue hasta que pasen.
- Un `git push` es rechazado en una rama distinta de `develop` → **STOP** e informa (en `develop` se aplica el rebase de §5.8.1).
- El usuario pide una operación fuera de la tabla §1.1 → **ERROR**: lista las operaciones válidas y detente.

---

## 1. Entrada y salida

### 1.1 Operaciones

**LIMIT**: exactamente una operación por invocación.

| Clave | Operación | Parámetros |
|-------|-----------|------------|
| `issue-create` | Crea el issue en GitHub, lo añade al Project (Todo) y devuelve su número | título, descripción, `[feature\|bug]` |
| `issue-start` | Crea la rama `<slug>-N` desde `develop`, su worktree y mueve la tarjeta a In Progress | número de issue `N` |
| `update` (alias `actualizar`) | Mergea `develop` en la rama del worktree | — (rama deducible) |
| `commit` | Agrupa los cambios por intención, crea commits estructurados y hace push | — (rama deducible) |
| `issue-finish` | Corre los tests, hace `--squash` en `develop`, push, cierra el issue en Done y borra worktree y rama | número de issue `N` (deducible) + mensaje opcional |
| `publish` | Avanza `PROD` (`main`/`master`) hasta `develop` (`--ff-only`) y push | — |
| `bajar` | Baja de GitHub `develop` y `PROD` | — |
| `subir` | Sube a GitHub `PROD`, `develop` y la rama de feature actual (si la hay) | — |

**Notas de compatibilidad**: `iniciar <rama>` y `finalizar <rama> "<mensaje>"` siguen aceptándose como equivalentes de bajo nivel de `issue-start`/`issue-finish` cuando el usuario pasa la rama de forma explícita. `release` y `master`/`main` ya no son operaciones separadas: se cubren con `publish`, porque este proyecto no usa rama `release`.

### 1.2 Salida

- Los comandos Git ejecutados, en el orden de la receta.
- Un resumen en la conversación (Fase 3). La skill **no escribe ficheros** del proyecto (solo crea/borra el directorio del worktree a través de `git worktree` y usa los scripts de `scripts/` para el tablero).

### 1.3 Repositorio principal y worktrees

- **`MAIN`**: el worktree principal, primera línea de `git worktree list`. Ahí viven `develop` y `PROD`; **MUST** estar en `develop` siempre que no se esté ejecutando una receta.
- **`PROD`**: la rama de producción del repositorio, que es `main` **o** `master` según el proyecto (nunca las dos). La resuelve la Fase 1 mirando qué rama existe en `origin`; en las recetas de §5 escribe siempre `PROD` y sustitúyelo por el nombre real al ejecutar.
  - ✅ CORRECTO: existe `origin/main` y no `origin/master` → `PROD=main`
  - ✅ CORRECTO: existe `origin/master` y no `origin/main` → `PROD=master`
  - ❌ INCORRECTO: dar por hecho `main` sin comprobarlo
  - ❌ INCORRECTO: existen las dos → **ERROR**, no elijas una por tu cuenta
- **`WT`** de un issue: carpeta hermana de `MAIN` llamada `<basename MAIN>-wt-<F>`. Ahí vive la rama `F` y es donde el usuario trabaja. Como `F = <slug>-N`, el worktree queda `../proveedores-wt-<slug>-N`.
  - ✅ CORRECTO: `MAIN=/home/u/dev/proveedores`, `F=login-45` → `WT=/home/u/dev/proveedores-wt-login-45`
  - ❌ INCORRECTO: `/home/u/dev/proveedores/wt-login-45` (dentro del repo, no hermano)
  - ❌ INCORRECTO: `/home/u/dev/login-45` (sin el prefijo `<repo>-wt-`)
- Deducción de `F` cuando no viene por argumento: si el directorio actual (`git rev-parse --show-toplevel`) es un worktree `…-wt-<F>` → `F` es su rama (`git branch --show-current`). Si el directorio actual es `MAIN` → pregunta `F` mostrando `git worktree list`.
- Deducción de `N`: los últimos dígitos de `F` tras el guion (`<slug>-<N>`). Si `F` no acaba en `-<número>` → pide el número de issue o el mensaje.
- `MAIN` y `WT` son **rutas absolutas**: en los comandos de shell sustitúyelas siempre por su valor real.
- **MUST** ejecutar todas las órdenes con `git -C <MAIN>` o `git -C <WT>` según la rama que tocan, para que la skill funcione igual desde cualquiera de los dos directorios.

### 1.4 Ramas protegidas

`main`, `master` y `develop` son **ramas oficiales** (`main` y `master` lo son las dos, sea cual sea `PROD`):

- **MUST NOT** crearlas, borrarlas, crearles worktree ni commitear directamente en ellas (el único commit permitido es el del `--squash` de `issue-finish` sobre `develop`).
- **MUST NOT** aceptarlas como nombre de rama de feature.
- **MUST** actualizarlas desde `origin` (§2.2) antes de cualquier operación que las toque.

---

## 2. Principios

### 2.1 Nunca `git pull`

- **MUST NOT** ejecutar `git pull` en ninguna de sus formas (tampoco `git pull --ff-only`).
- Para actualizar una rama desde el remoto usa **siempre** `git fetch --prune` + `git merge --ff-only origin/<rama>` (§2.2).
- Motivo: así decides tú qué pasa cuando las historias han divergido, en vez de que lo decida la configuración `pull.*` de la máquina.

### 2.2 Modos de trabajo: simple vs completo

Este skill soporta dos modos de trabajo, determinados por la posición actual y la configuración:

**Modo `simple`**: en la carpeta principal y en la rama `develop`. Para cambios pequeños.

- Se trabaja directamente en `develop`.
- `/do-git-flow commit` agrupa cambios, crea commits con issues y hace push a `origin/develop`.
- No se crean ramas de issue ni worktrees aparte; el issue número se deduce o se pregunta.

**Modo `completo`**: en una rama de issue con su worktree. Para trabajos largos o aislados.

- Se crea un issue y su rama/worktree con `/do-git-flow issue-start N`.
- Se trabaja en el `WT`.
- `/do-git-flow commit` en el worktree crea commits sin type/#N (solo descripción).
- `/do-git-flow issue-finish N` junta todo en `develop` con squash, cierra el issue y borra el worktree.
- El modo `completo` usa la receta del skill del profesor `do-git-commit`/`do-git-issue-close` para el manejo de issues.

La forma de trabajar actual y cómo encajan `do-git-flow`, `do-git-issue-create` y `do-git-issue-close` está explicada en la sección «Modos de trabajo» de esta skill.

### 2.3 Qué merge para qué salto

| Salto | Orden | Por qué |
|-------|-------|---------|
| feature → `develop` | `git merge --squash F` + `git commit` | los microcommits de la feature se funden en uno |
| `develop` → feature | `git merge develop` | los conflictos se resuelven en la feature, da igual crear commits |
| `develop` → `PROD`, `origin/R` → `R` | `git merge --ff-only` | nunca debe hacer falta un commit nuevo; si lo hace, algo va mal |
| `origin/develop` → `develop` con commits locales | `git rebase origin/develop` | reordena los commits locales detrás de los remotos |

### 2.4 Ejecución literal y visible

- **MUST** ejecutar los comandos uno a uno, en el orden de la receta, y parar en el primero que falle.
- **MUST NOT** encadenar toda la receta con `&&` en una sola llamada: si algo falla a mitad necesitas saber en qué paso.
- **MUST NOT** añadir opciones no listadas (`--force`, `--no-verify`, `-X theirs`, `worktree remove --force`, …).
- **MUST NOT** tocar el índice de `MAIN` fuera del commit del `--squash` de `issue-finish`.

---

## 3. Fase 0 — Elegir la operación

1. Si `$ARGUMENTS` trae una clave de §1.1 → úsala y salta a la Fase 1.
2. Si no, pregunta con `AskUserQuestion` en **dos pasos** (la herramienta admite 4 opciones por pregunta):
   - Pregunta 1 — "¿Qué quieres hacer?":
     - **Issue** (crear / iniciar / finalizar)
     - **Trabajo diario** (actualizar mi rama / hacer commit)
     - **Sincronizar con GitHub** (bajar / subir / publicar en producción)
   - Pregunta 2 — las operaciones del grupo elegido, con la descripción de §1.1.
3. Pide los parámetros que falten, **LIMIT**: 1 pregunta por parámetro:
   - `issue-create` sin título/descripción → pide ambos. La etiqueta por defecto es `feature`.
   - `issue-start`/`issue-finish` sin `N` → pide el número de issue.
   - `update`/`commit` sin rama y no deducible (§1.3) → pregunta cuál, listando `git worktree list`.
   - `issue-finish` sin mensaje → pregúntalo. Si no lo da, propón `feat(#N): <título del issue>` (o `fix(#N): …` si el issue es un bug).

---

## 4. Fase 1 — Localizar y comprobar

```bash
git worktree list                 # 1ª línea = MAIN
git -C MAIN branch --show-current # MUST ser develop
git -C MAIN status --porcelain    # MUST estar vacío
git -C MAIN remote get-url origin # MUST existir
git -C MAIN fetch --prune
git -C MAIN branch -r --list origin/master origin/main   # MUST devolver exactamente una línea → PROD
```

1. Calcula `MAIN` y, si la operación tiene rama de feature `F`, `WT = $(dirname MAIN)/$(basename MAIN)-wt-F`.
2. `MAIN` fuera de `develop` o sucio → **STOP** (ver STOP conditions).
3. Resuelve `PROD` (§1.3): `origin/main` → `PROD=main`; `origin/master` → `PROD=master`; ninguna o las dos → **ERROR**. Este `fetch --prune` sustituye al primero de la receta de §5 (no lo repitas).
4. Si hay `WT` (`update`, `commit`, `issue-finish`, `subir` desde un worktree):
   - `test -d WT` **MUST** existir y `git -C WT branch --show-current` **MUST** ser `F`; si no → **ERROR**: el worktree no sigue la convención §1.3, el usuario lo arregla a mano.
   - `git -C WT status --porcelain` **MUST** estar vacío en `update` e `issue-finish`; si no → **STOP**. En `commit` el worktree debe estar **sucio** (si está limpio, no hay nada que commitear).
5. En `issue-start`, valida el nombre: **MUST NOT** ser una rama protegida, ni existir ya la rama (`git branch --list F` y `git branch -r --list origin/F` vacíos), ni existir la carpeta `WT` (`test -e WT` falso).

---

## 5. Fase 2 — Ejecutar la receta

### 5.1 `issue-create "<título>" "<descripción>" [feature|bug]`

```bash
bash <MAIN>/scripts/issue_create.sh "<título>" "<descripción>" "<feature|bug>"
```

- Se ejecuta desde `MAIN` (o con la ruta absoluta al script del worktree principal).
- El script crea el issue con `gh`, lo añade al Project y **devuelve el número `N`** por stdout.
- Si el script no existe o `gh` no está autenticado → **STOP** y muestra el comando `gh issue create` equivalente para que el usuario lo resuelva.
- En el informe final muestra `N` y el siguiente paso: `/do-git-flow issue-start N`.

### 5.2 `issue-start N`

```bash
git -C MAIN fetch --prune
git -C MAIN switch develop
git -C MAIN merge --ff-only origin/develop
gh issue view N --json title --jq .title          # base para el slug
git -C MAIN worktree add -b <slug>-N WT develop   # crea la rama y su worktree hermano
git -C WT push --set-upstream origin <slug>-N
bash <MAIN>/scripts/issue_in_progress.sh N
```

- Genera `<slug>` desde el título del issue: minúsculas, sin acentos, solo `[a-z0-9-]`, sin guiones repetidos, máximo 40 caracteres. La rama es `<slug>-N`.
- Si `gh issue view` falla, pide al usuario el slug antes de crear nada.
- Si el script de la tarjeta falla, **no deshagas** rama ni worktree: informa del error y del comando exacto (`bash <MAIN>/scripts/issue_in_progress.sh N`) para reintentarlo.
- En el informe final indica al usuario que trabaje en `WT` (`cd WT`): `MAIN` se queda en `develop`.

### 5.3 `update` (develop → feature)

```bash
git -C MAIN fetch --prune
git -C MAIN merge --ff-only origin/develop
git -C WT merge develop
```

- Conflicto en `git merge develop` → **STOP** con §6.4.

### 5.4 `commit`

Objetivo: agrupar por **intención** (no por tipo de fichero), crear commits con mensaje estructurado y subir la rama.

1. Inspecciona el worktree:

   ```bash
   git -C WT status --porcelain
   git -C WT diff --stat
   git -C WT diff
   ```

   Si está limpio → informa de que no hay nada que commitear y termina sin tocar nada.
2. Agrupa los cambios por intención. Ningún fichero puede estar en dos grupos. Si la intención no está clara, pregunta al usuario una sola vez antes de commitear.
3. **MUST NOT** añadir secretos ni artefactos: `.env`, `tmp/`, `node_modules/`, `target/`, `dist/`, claves o IBAN completos. Si aparecen sin seguimiento, avisa y déjalos fuera.
4. Por cada grupo, en orden:

   ```bash
   git -C WT add <archivos-del-grupo>
   git -C WT commit -m "<tipo>(#N): <resumen>" -m "<detalle de qué y por qué>"
   ```

   Tipos admitidos: `feat`, `fix`, `refactor`, `test`, `docs`, `style`, `perf`, `build`, `ci`, `chore`. El asunto en imperativo, ≤ 72 caracteres; el cuerpo explica el cambio y, si aplica, la decisión.
5. Sube la rama:

   ```bash
   git -C WT push
   ```

- Si el push se rechaza en `F` → **STOP** con §5.8.2.
- En el informe final lista cada commit creado y confirma el push.

**Modo `simple` vs `complete` note**: En el modo `simple` (sobre `develop`), los commits incluyen `type(#N)`. En el modo `complete` (sobre una rama de issue), los commits llevan solo la descripción y el issue se cierra después con `do-git-flow issue-finish`.

### 5.5 `issue-finish N` (o `finalizar [F] "<mensaje>"`)

Requisito: el worktree **MUST** estar limpio (los cambios ya se han commiteado con `commit`).

```bash
git -C MAIN fetch --prune
git -C MAIN merge --ff-only origin/develop
git -C WT merge develop                     # los conflictos se resuelven en la feature, no en develop
# cada bloque de tests se ejecuta desde su propia carpeta:
(cd <WT>/backend && mvn package)            # unitarios + arquitectura: compuerta obligatoria
(cd <WT>/tests && npm run test:api)         # obligatorio si la app está levantada
(cd <WT>/tests && npm run test:e2e)         # obligatorio si la app está levantada
git -C MAIN merge --squash F
git -C MAIN commit -m "<mensaje>"
git -C MAIN push
git -C MAIN push origin --delete F
git -C MAIN worktree remove WT              # antes que borrar la rama local: no se puede borrar una rama con worktree
git -C MAIN branch --delete --force F       # --force porque tras un --squash git no considera la rama mergeada
bash <MAIN>/scripts/issue_close.sh N
```

- **Tests primero**: si `mvn package` falla → **STOP**, no se hace merge ni se cierra el issue. Si la aplicación no está levantada, los tests de `tests/` no se pueden ejecutar: dilo explícitamente y no los inventes.
- Worktree sucio → **STOP**: pide `/do-git-flow commit` y vuelve a lanzar `issue-finish`.
- Conflicto en `git merge develop` → **STOP** con §6.4 (y el usuario relanza `issue-finish` al resolverlo).
- Conflicto en `git merge --squash` → **STOP** con §6.2. No debería ocurrir tras el paso anterior.
- `git push` rechazado (`fetch first`) → aplica §5.8.1 (rebase) y repite el `git push`.
- **MUST NOT** borrar el worktree ni la rama hasta que el `git push` de `develop` haya terminado bien.
- `worktree remove` falla por ficheros sin seguimiento → **STOP** y lista los ficheros; **MUST NOT** usar `--force`.
- Si el script de cierre falla, el merge ya está hecho: informa y deja el comando exacto (`bash <MAIN>/scripts/issue_close.sh N`) para reintentarlo, sin deshacer el merge.
- Si el directorio actual era `WT`, al acabar ya no existe: dilo explícitamente en el informe y pide al usuario `cd MAIN`.

### 5.6 `publish` (develop → PROD)

```bash
git -C MAIN fetch --prune
git -C MAIN merge --ff-only origin/develop
git -C MAIN switch PROD
git -C MAIN merge --ff-only origin/PROD
git -C MAIN merge --ff-only develop
git -C MAIN push
git -C MAIN switch develop
```

- Si `git merge --ff-only develop` falla → **STOP** con §6.3: `PROD` tiene commits que `develop` no tiene.
- Este proyecto **no usa `release`**; no crees esa rama.

### 5.7 `bajar`

```bash
git -C MAIN fetch --prune
git -C MAIN merge --ff-only origin/develop
git -C MAIN switch PROD
git -C MAIN merge --ff-only origin/PROD
git -C MAIN switch develop
```

### 5.8 `subir`

1. Para cada rama `R` de `PROD`, `develop`, en ese orden (así `MAIN` acaba en `develop`):

   ```bash
   git -C MAIN switch R
   git -C MAIN push
   ```

2. Si el directorio actual es un worktree `WT` de una feature `F`: `git -C WT push`.

#### 5.8.1 Push rechazado en `develop`

```bash
git -C MAIN fetch --prune
git -C MAIN rebase origin/develop
git -C MAIN push
```

- Conflicto en el `rebase` → **STOP** con §6.1.

#### 5.8.2 Push rechazado en `PROD` o `F`

- `PROD` → **STOP**: alguien ha subido commits a una rama oficial que no tienes; informa y recomienda `bajar`.
- `F` (feature) → **STOP**: la rama tiene commits remotos que no tienes (otro equipo, otro ordenador); informa y deja que el usuario decida.

---

## 6. Instrucciones ante conflicto (lo que le dices al usuario en el STOP)

**MUST** mostrar la salida de `git status` del directorio afectado (`MAIN` o `WT`) y, según la orden que falló, exactamente este bloque:

### 6.1 Conflicto en `git rebase origin/develop` (en `MAIN`)

```bash
# edita cada fichero marcado con <<<<<<< ======= >>>>>>>>
git add <fichero>
git rebase --continue      # repetir si hay más commits en conflicto
git push
# para dejarlo como estaba: git rebase --abort
```

### 6.2 Conflicto en `git merge --squash F` (en `MAIN`)

```bash
# edita cada fichero en conflicto
git commit -m "<mensaje>"  # el commit que de todas formas iba a hacerse
git push
```

### 6.3 Conflicto en `git merge --ff-only`

Un fast-forward **nunca** produce conflicto. Si falla es porque la rama destino tiene commits propios → **STOP** y explica cuál (`git log origin/R..R --oneline`).

### 6.4 Conflicto en `git merge develop` (en `WT`)

```bash
# edita cada fichero en conflicto
git add <fichero>
git merge --continue
git push
# para dejarlo como estaba: git merge --abort
```

---

## 7. Fase 3 — Informar

Responde con:

1. La operación realizada y la lista de comandos ejecutados.
2. Dónde queda el usuario: `MAIN` en `develop`, y el `WT` creado (tras `issue-start`) o borrado (tras `issue-finish`, con el aviso de `cd MAIN` si estaba dentro).
3. Si hubo **STOP**: el paso exacto en que se paró, el directorio (`MAIN`/`WT`), el bloque de §6 que aplica y qué operación relanzar después.

---

## Quick Guidelines

- **Una** operación por invocación; sin argumento, se pregunta en dos pasos con casillas.
- Comandos del proyecto: `issue-create`, `issue-start`, `update`, `commit`, `issue-finish`, `publish`, más los sincronizadores `bajar`/`subir`.
- `PROD` es `main` o `master`, la que exista en `origin` (ninguna o las dos → **ERROR**); nunca des por hecho una de ellas. Este proyecto usa `main`.
- `MAIN` (1ª línea de `git worktree list`) vive siempre en `develop`; cada issue `F=<slug>-N` vive en el worktree hermano `<repo>-wt-F`, que `issue-start` crea y `issue-finish` borra. Toda orden va con `git -C MAIN` o `git -C WT`.
- Nunca `git pull`: siempre `git fetch --prune` + `git merge --ff-only origin/<rama>`.
- `main`/`master`/`develop` están protegidas: solo se tocan por las recetas de §5 y siempre tras actualizarlas desde `origin`.
- feature→`develop` con `--squash` + commit; `develop`→feature con `merge`; `develop`→`PROD` y `origin/R`→`R` con `--ff-only`; `origin/develop` con commits locales → `rebase`.
- `commit` agrupa por intención, usa `<tipo>(#N): <resumen>` y sube la rama; nunca añade secretos ni artefactos.
- `issue-finish` corre `mvn package` (y API/E2E si la app está arriba) **antes** del squash; tests en rojo o worktree sucio → **STOP**.
- Worktree sucio (cuando se exige limpio), `MAIN` fuera de `develop`, conflicto o push rechazado fuera de `develop` → **STOP** con las instrucciones literales de §6; **MUST NOT** resolver conflictos, hacer `stash`, `--force` ni abortar merges por tu cuenta.
- Comandos uno a uno, en orden, parando en el primero que falla.

**Modo simple vs completo**: Para usar el modo `complete` (con issue branches y worktrees), el usuario debe crear la rama y worktree primero con `/do-git-flow issue-start N`. El modo `simple` es el default y funciona directamente sobre `develop` sin crear ramas adicionales.