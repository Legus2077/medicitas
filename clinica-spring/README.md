# Clínica · Spring Boot + Thymeleaf + REST

Puerto: **8081**. Usa la misma base `clinica` de XAMPP (`db/schema.sql`, `db/seed.sql`).

## Requisitos
- JDK 21 (`JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot`)
- MariaDB de XAMPP corriendo en 3306, usuario `root`, clave vacía
- No hace falta instalar Maven: se usa `mvnw.cmd`

## Ejecutar
```powershell
$env:JAVA_HOME = 'C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot'
.\mvnw.cmd spring-boot:run
```
O, si ya compilaste:
```powershell
& "$env:JAVA_HOME\bin\java.exe" -jar target\clinica-spring.jar
```

## Rutas
| Tipo | URL |
|---|---|
| Inicio | http://localhost:8081/ |
| CRUDs Thymeleaf | `/especialidades`, `/medicos`, `/pacientes`, `/citas` |
| API REST (Angular) | `/api/citas`, `/api/medicos`, `/api/pacientes`, `/api/especialidades`, `/api/horarios` |
| Reportes | `/reportes/citas/pdf`, `/reportes/citas/excel` |

Cada CRUD tiene listar, `/nuevo`, `/editar/{id}`, `/guardar` (POST) y `/eliminar/{id}`.

## Regla de negocio
Un médico no puede tener dos citas vigentes en la misma fecha y hora. Las citas
`CANCELADA` liberan el horario (se valida en `CitaServiceImpl`, no con índice único).

## SOLID en el código
- `CrudService<T>` y sus implementaciones: inversión de dependencias + inyección por constructor.
- `ReporteExporter`: abierto/cerrado; `PdfReporteExporter` y `ExcelReporteExporter` se resuelven por bean name.
- Controladores → servicios → repositorios: responsabilidades separadas.

## Guion de demo (2 min)
1. Abrir `/`, mostrar contadores.
2. Entrar a `/citas`, crear una cita y editarla.
3. En `/citas/nuevo`, pulsar **Ver horarios libres** (AJAX a `/api/horarios`).
4. Descargar PDF y Excel.
5. Abrir `/api/citas` para mostrar el JSON que consume Angular.
