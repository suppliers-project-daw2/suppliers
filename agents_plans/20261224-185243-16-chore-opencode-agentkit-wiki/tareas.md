# Plan de Tareas - Issue 16 (Agent-Kit, Wiki y Skills)

- [ ] **Desinstalar versión previa de `agent-kit`**: Borrar `.opencode/skills/*`.
- [ ] **Instalar versión más reciente de `agent-kit`**: Descargar el instalador actualizado de `logongas/agent-kit` y ejecutar `./agent-kit-install.sh --grupos java,angular`.
- [ ] **Limpieza de Wiki**: Eliminar páginas `.md` desactualizadas en `agents_wiki/` (conservando obligatoriamente `OKF.md`, `wiki-read.md` y `wiki-update.md`).
- [ ] **Personalización de Skill Java**: Añadir directivas de DTOs e inmutabilidad en `.opencode/skills/java/java-spring-framework.md`.
- [ ] **Personalización de Skill Angular**: Añadir directivas de componentes en `paginas/` y **Signals** en `.opencode/skills/angular/angular-developer.md`.
- [ ] **Personalización de Skill `do-plan`**: Añadir directiva de rutas explícitas en `.opencode/skills/global/do-plan.md`.
- [ ] **Sustituir invocaciones globales**: Reemplazar `@do-plan` y `@do-plan-aplicar` por sus rutas explícitas relativas.
- [ ] **Reindexar memoria**: Ejecutar `/do-wiki-update`. 
