# Bloque JSP/Servlet — Sistema de Citas (Clínica)

Aplicación web Java con **JSP + Servlet + DAO + JDBC** desplegada en el Tomcat 8.5 de XAMPP.
Cubre 4 mantenimientos (CRUD) y 2 consultas AJAX de la rúbrica.

## Cómo ejecutarla

1. Abrir **XAMPP Control Panel** y arrancar **MySQL**.
2. Ejecutar:

```powershell
powershell -ExecutionPolicy Bypass -File .\build.ps1
```

El script compila, copia la aplicación a `C:\xampp\tomcat\webapps\clinica`
y arranca Tomcat.

3. Abrir: **http://localhost:8080/clinica/**

> Si Tomcat ya estaba corriendo, el script lo reinicia solo.
> Si cambiaron la contraseña de `root` en MySQL, editar `src/pe/edu/clinica/dao/Conexion.java`.

## Qué incluye

| Módulo | Operaciones | URL |
|---|---|---|
| Especialidades | listar, crear, editar, eliminar | `/especialidades` |
| Médicos | listar, crear, editar, eliminar | `/medicos` |
| Pacientes | listar, crear, editar, eliminar | `/pacientes` |
| Citas | listar, crear, editar, eliminar | `/citas` |

**Consultas AJAX** (página `Agenda / AJAX`):
- `GET /api/horarios?medicoId=1&fecha=2026-12-01` → cupos libres de 08:00 a 17:00.
- `GET /api/buscar?texto=jose&estado=PROGRAMADA` → citas filtradas por paciente, DNI o médico.

La agenda usa **jQuery + JSON** y muestra los resultados sin recargar la página.

## Estructura

```
clinica-jsp/
├── src/pe/edu/clinica/
│   ├── modelo/      Especialidad, Medico, Paciente, Cita
│   ├── dao/         Conexion, CrudDAO (interfaz), *DAO
│   └── web/         Servlets, ApiServlet, FiltroUTF8, Json
├── web/
│   ├── WEB-INF/     web.xml, cabecera/pie, classes, lib (driver MariaDB)
│   ├── especialidades/ medicos/ pacientes/ citas/
│   ├── vendor/      Bootstrap y jQuery locales (funciona sin internet)
│   └── index.jsp
└── build.ps1
```

## SOLID visible en el código

- **D** — Los servlets dependen de `CrudDAO<T>`, no de la implementación JDBC.
- **S** — Modelo, persistencia (`DAO`), control (`Servlet`) y vista (`JSP`) separados.
- **O** — Se pueden agregar nuevas entidades implementando `CrudDAO` sin tocar los servlets existentes.
- **I** — Interfaz pequeña con solo las 4 operaciones necesarias.

## Guion de demostración (3 minutos)

1. Abrir `/especialidades` → crear una, editarla y eliminarla.
2. Abrir `/pacientes` → crear un paciente (validación de DNI de 8 dígitos).
3. Abrir `/citas` → programar una cita.
4. Intentar la **misma cita** para el mismo médico, fecha y hora → aparece el mensaje
   “Ese médico ya tiene una cita en esa fecha y hora”.
5. Abrir **Agenda / AJAX** → elegir médico y fecha → ver horarios libres (consulta 1).
6. Buscar por DNI o nombre y filtrar por estado (consulta 2).
7. Abrir la pestaña **Network** del navegador para evidenciar las peticiones `api/horarios` y `api/buscar`.

## Notas técnicas

- Java 21 (Temurin) compilando con `--release 17` para compatibilidad con Tomcat 8.5.
- `javax.servlet.*` porque Tomcat 8.5 implementa Java EE 8 (no Jakarta).
- Driver `mariadb-java-client-2.7.12.jar` incluido en `WEB-INF/lib`.
- La regla de no duplicar citas se valida en `CitaDAO`: una cita `CANCELADA` libera el horario.
- La base se crea con `../db/schema.sql` y `../db/seed.sql`.

## Siguiente bloque

`clinica-spring/` — los mismos 4 mantenimientos con **Spring Boot + Thymeleaf**,
API REST para Angular y exportación a PDF/Excel.
