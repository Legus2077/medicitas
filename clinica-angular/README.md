# Clínica · Angular + Spring Boot

Dos aplicaciones (pantallas) Angular que consumen la API REST del módulo Spring en `http://localhost:8081/api`.

## Requisitos
- Node 24 / npm 11
- Spring Boot corriendo en el puerto 8081 (ver `../clinica-spring/README.md`)

## Ejecutar
```powershell
npm install
npm start
```
Abrir http://localhost:4200

## Compilar para producción
```powershell
npm run build
```
Salida: `dist/clinica-angular/browser` (servir con Nginx en Ubuntu).

## Pantallas
1. **Listado de citas** (`ListaCitas`): `GET /api/citas`, filtro por texto y estado, y `DELETE /api/citas/{id}`.
2. **Registro de citas** (`NuevaCita`): `GET /api/medicos`, `GET /api/pacientes`, `GET /api/horarios` y `POST /api/citas`.

`ApiService` concentra todas las URLs. `app.config.ts` registra `provideHttpClient()`.
El CORS está habilitado en `ApiController` para `http://localhost:4200`.

## Guion de demo
1. Abrir `http://localhost:4200` → pestaña 1: filtrar por "Ana" y por estado.
2. Pestaña 2: elegir paciente, médico y fecha → se cargan los horarios libres desde el API.
3. Guardar → mensaje con el ID de la cita creada; ver el POST 201 en Network.
4. Volver a la pestaña 1 y actualizar: la cita nueva aparece.
