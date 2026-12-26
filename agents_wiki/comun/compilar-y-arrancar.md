---
description: Instrucciones de compilación y arranque del proyecto, y reorganización de skills
---

# Cómo compilar y arrancar el proyecto

## Compilación y ejecución

- **Back-end (Java/Spring Boot)**: Ejecutar `mvn spring-boot:run` desde la carpeta `backend/`.
- **Front-end (Angular)**: Ejecutar `pnpm install` y luego `pnpm start` desde la carpeta `frontend/`.

## Reorganización de skills

Como parte de la issue #17 `eliminar_subcarpeta_global_skills_proyecto`, se ha eliminado la carpeta global de skills `.opencode/skills/global/`. Los cambios principales son:

- **Skills eliminados**: Se han removido los symlinks a `agent-kit/skills/` que estaban en `.opencode/skills/global/`. Los skills eliminados incluyen:
  - `angular-developer`
  - `angular-material-developer`
  - `do-agent-progress`
  - `do-git-commit`
  - `do-git-issue-close`
  - `do-git-issue-create`
  - `do-git-update`
  - `do-plan`
  - `do-plan-aplicar`
  - `do-programar`
  - `do-wiki-update`
  - `k-wiki`
  - `java-spring-framework`

- **Nueva estructura de skills angular**: Se ha creado la carpeta `.opencode/skills/angular/` con skills específicos para el front-end Angular, incluyendo `angular-developer` y una carpeta `java/`.

**Regla general**: Los skills ya no viven en una carpeta global compartida, sino que se ubican por worktree o proyecto. Los skills específicos de Angular se mantienen en `.opencode/skills/angular/` mientras que los skills del backend Java han sido removidos de la configuración global.

> **Nota**: Si se necesita algún skill que fue eliminado, consultar la documentación del `agent-kit` original o re-crear el skill según sea necesario.
