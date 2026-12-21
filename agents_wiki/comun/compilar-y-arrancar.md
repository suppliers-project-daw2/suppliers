---
type: tecnico
description: "Cómo arrancar MariaDB, el backend y el frontend en local, y problemas habituales."
---

# Compilar y arrancar

Pasos para levantar el proyecto completo en local (Windows).

## 1. MariaDB

El backend se conecta a **MariaDB local**, no a H2:

- Servidor: `localhost:3307`
- Base de datos: `proveedores_db`
- Usuario / contraseña: `root` / `root` (se pueden cambiar con `DB_USERNAME` y `DB_PASSWORD`)

Si el servicio no está arrancado:

```powershell
net start MariaDB
```

Comprobación rápida (el cliente `mysql` puede estar en `C:\Program Files\MySQL\MySQL Server 9.1\bin\mysql.exe`):

```powershell
mysql -h 127.0.0.1 -P 3307 -u root -proot -e "SELECT VERSION();"
```

No hay que crear las tablas a mano: las migraciones (`V1` comunidades, `V2` provincias, `V3` municipios) crean el esquema y cargan los datos INE al arrancar el backend.

## 2. Backend

```powershell
cd backend
mvn spring-boot:run
```

Verificar:

```powershell
Invoke-RestMethod http://localhost:8080/api/comunidades-autonomas
```

Debe devolver 19 comunidades autónomas. La API queda en `http://localhost:8080`.

## 3. Frontend

```powershell
cd frontend
npm start
```

Abrir <http://localhost:4200/comunidades-autonomas>. El listado y el detalle leen de la API; el proxy `/api` → `http://localhost:8080` está configurado en `frontend/proxy.conf.json`.

## Problemas habituales

- **El backend no arranca**: comprobar que el servicio `MariaDB` está activo y escuchando en el puerto `3307`.
- **El frontend muestra un aviso de error**: el backend no está arrancado o el proxy no llega al puerto `8080`.
- **Quieres empezar con la BD limpia**: `DROP DATABASE proveedores_db; CREATE DATABASE proveedores_db;` y reiniciar el backend para que se vuelvan a cargar las migraciones.
