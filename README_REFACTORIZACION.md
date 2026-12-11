# Refactorización de Skills

## Resumen

Hemos actualizado las skills del proyecto para alinearlas con las skills estándar del repositorio `logongas/agent-kit`.

### Skills Eliminadas (específicas del proyecto)
- `do-code`
- `do-sdd`
- `k-calidad-codigo`
- `k-convenciones-backend`
- `k-convenciones-frontend`
- `do-git-flow`

### Skills Añadidas (del agente-kit)
- `do-agent-progress`
- `do-git-commit`
- `do-git-issue-close`
- `do-git-issue-create`
- `do-git-update`
- `do-plan`
- `do-plan-aplicar`
- `do-programar`
- `do-wiki-update`
- `human-markdown`
- `k-wiki` (se mantenía)
- `playwright-cli`
- `playwright-cli.instalar.py`

### Estructura Actual
```
.skills/global/
├── do-agent-progress
├── do-git-commit
├── do-git-issue-close
├── do-git-issue-create
├── do-git-update
├── do-plan
├── do-plan-aplicar
├── do-programar
├── do-wiki-update
├── human-markdown
├── k-wiki
├── playwright-cli
└── playwright-cli.instalar.py
```

## Flujo Actual
A partir de ahora se seguirá el flujo definido en el README.md del agente-kit, usando skills estándar en lugar de las específicas del proyecto.

### Operations Soportadas
- `issue-create`
- `issue-start`
- `commit`
- `issue-finish`
- `publish`
- `bajar`
- `subir`