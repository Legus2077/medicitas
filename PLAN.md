# Plan mínimo viable — Sistema de Citas Clínica

Entrega: 1 día. Objetivo: **pasar la rúbrica con lo indispensable**, sin lustre innecesario.

## Regla de oro
Una sola base (`db/schema.sql` + `db/seed.sql`), **4 entidades** (Especialidad, Médico,
Paciente, Cita) y el **mismo CRUD replicado** en cada tecnología.

## Avance real (marcar lo que ya está verificado)

| Rubro | Estado | Evidencia |
|---|---|---|
| BD física/lógica | ✅ | `db/schema.sql` (4 tablas + FK), `db/seed.sql` (3/3/4/5 filas) |
| Requerimientos + matriz | ⏳ | se escribe en el informe |
| HU + tareas + criterios | ⏳ | se escribe en el informe |
| SOLID | ✅ | `CrudService<T>`, repositorios, `ReporteExporter`, inyección por constructor |
| JSP/Servlet (4 CRUD) | ✅ | `clinica-jsp`, probado en Tomcat 8.5/:8080 |
| 2 consultas AJAX | ✅ | `/api/horarios`, `/api/buscar` + `citas/agenda.jsp` |
| DAO + jQuery | ✅ | mismos DAO, pestañas CRUD en `citas/agenda.jsp` |
| Spring + Thymeleaf (4 CRUD) | ✅ | `clinica-spring`, 12 rutas probadas con HTTP 200 |
| Angular (2 apps) | ✅ | `clinica-angular`, POST real 201 verificado en navegador |
| PDF / Excel | ✅ | `/reportes/citas/pdf` y `/reportes/citas/excel` descargados |
| Ubuntu + Windows | ⏳ | lo hace el compañero (virtualización desactivada aquí) |
| Informe + PPT | ⏳ | pendiente |

## Puertos (corregidos)
- **8080** → Tomcat 8.5, módulo JSP (`http://localhost:8080/clinica/`)
- **8081** → Spring Boot (`http://localhost:8081/`)
- **4200** → Angular (`ng serve`)
- **3306** → MariaDB de XAMPP
- **80** → Nginx en Ubuntu (fase del compañero)

## Stack
- JDK 21 en `C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot` (no el Java 26 del `javapath`).
- XAMPP: MariaDB 10.4 + Tomcat 8.5.96. JSP usa `javax.servlet.*`; Spring usa `jakarta.*` (Boot 3.5.16).
- Maven no hace falta: `clinica-spring\mvnw.cmd`.
- Angular 20 con Node 24.
- **No se usa Eclipse**: todo se edita en VS Code. Abrir esta carpeta:
  `C:\Users\agus_\Downloads\Soluciones web examen final\clinica-min`

## Arranque rápido (Windows)
1. XAMPP → iniciar **MySQL** y **Tomcat**.
2. JSP: `cd clinica-jsp` → `powershell -ExecutionPolicy Bypass -File .\build.ps1` → `http://localhost:8080/clinica/`
3. Spring: `cd clinica-spring` → `$env:JAVA_HOME='...jdk-21...'` → `.\mvnw.cmd spring-boot:run` → `http://localhost:8081/`
4. Angular: `cd clinica-angular` → `npm start` → `http://localhost:4200`

## Para el compañero (Ubuntu)
- Copiar `clinica-spring/target/clinica-spring.jar` y `clinica-angular/dist/clinica-angular/browser`.
- MariaDB: ejecutar `db/schema.sql` y `db/seed.sql`.
- `java -jar clinica-spring.jar` (systemd) + Nginx sirviendo Angular con `proxy_pass /api/ → localhost:8081/api/`.
- Probar desde Windows: `http://<IP-UBUNTU>/`.

## Checklist de sustentación
- [x] 4 CRUD reales en JSP y en Spring.
- [x] 2 consultas AJAX visibles en Network.
- [x] Angular llama a Spring por HTTP (datos no quemados).
- [x] PDF y Excel se descargan.
- [ ] Sistema abierto desde Windows con la IP de Ubuntu.
- [x] SOLID señalado en el código.
- [ ] Cada rubro con captura en el informe.
