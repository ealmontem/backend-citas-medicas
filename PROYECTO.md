# 🏥 Citas Médicas — Contexto del Proyecto

## Stack Tecnológico

| Capa | Tecnología |
|------|------------|
| Backend | Spring Boot 4 · Java 25 |
| Base de Datos | PostgreSQL (local) |
| Frontend | React · Vite · Bootstrap |
| Herramientas | DBeaver · Postman |

---

## Configuración

| Parámetro | Valor |
|-----------|-------|
| Package base | `com.ealmonte.app` |
| Base de datos | `citas_medicas` |
| Backend URL | `http://localhost:8080` |
| Frontend URL | `http://localhost:5173` |
| `ddl-auto` | `update` (Hibernate crea/actualiza tablas automáticamente) |

### `application.properties`
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/citas_medicas
spring.datasource.username=postgres
spring.datasource.password=tu_password_aqui
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
spring.application.name=citas-medicas
```

---

## Dependencias (Spring Initializr)

- Spring Web
- Spring Data JPA
- PostgreSQL Driver
- Validation

---

## Flujo de Trabajo Acordado

```
Spring Boot (REST) → Probar en Postman → React (UI)
Paso a paso, feature por feature ✅
```

---

## Arquitectura del Proyecto

```
com.ealmonte.app
├── model/
├── dto/
├── repository/
├── service/
├── controller/
└── exception/
```

---

## Decisiones Técnicas Importantes

| Decisión | Razón |
|----------|-------|
| `@SQLRestriction("activo = true")` en `Paciente` | Filtro global automático para soft delete |
| Queries nativas para inactivos | Única forma de saltar `@SQLRestriction` |
| DTOs separados (Request / Response) | Desacoplar API del modelo, controlar campos expuestos |
| `fromEntity()` estático en ResponseDTO | Centralizar lógica de mapeo |
| Inyección por constructor | Buena práctica sobre `@Autowired` en campo |
| `@Transactional(readOnly = true)` en Service | Optimización para operaciones de solo lectura |
| `GlobalExceptionHandler` con `@RestControllerAdvice` | Respuestas de error JSON consistentes en toda la API |
| `@CrossOrigin(origins = "http://localhost:5173")` | Permitir peticiones desde React |

---

## Progreso del Backend

### ✅ Módulo Paciente — Completado

| Clase | Package | Estado |
|-------|---------|--------|
| `Paciente.java` | `model` | ✅ |
| `PacienteRepository.java` | `repository` | ✅ |
| `ResourceNotFoundException.java` | `exception` | ✅ |
| `GlobalExceptionHandler.java` | `exception` | ✅ |
| `PacienteRequestDTO.java` | `dto` | ✅ |
| `PacienteResponseDTO.java` | `dto` | ✅ |
| `PacienteService.java` | `service` | ✅ |
| `PacienteController.java` | `controller` | ✅ |

### Endpoints REST — Paciente

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/pacientes` | Listar pacientes activos |
| GET | `/api/pacientes/{id}` | Buscar paciente por ID |
| GET | `/api/pacientes/inactivos` | Listar pacientes inactivos |
| GET | `/api/pacientes/buscar?termino=` | Buscar por nombre, apellido o cédula |
| POST | `/api/pacientes` | Crear nuevo paciente |
| PUT | `/api/pacientes/{id}` | Actualizar paciente |
| PUT | `/api/pacientes/{id}/reactivar` | Reactivar paciente inactivo |
| DELETE | `/api/pacientes/{id}` | Soft delete (activo = false) |

---

## Progreso del Frontend (React)

### ⏳ Pendiente — Módulo Paciente

| Componente | Estado |
|------------|--------|
| Listado de pacientes activos | ⏳ |
| Formulario crear / editar | ⏳ |
| Soft delete con confirmación | ⏳ |
| Listado de pacientes inactivos | ⏳ |
| Reactivar paciente | ⏳ |
| Buscador en tiempo real | ⏳ |

---

## Próximos Módulos

```
✅ Módulo Paciente (Backend)
⏳ Módulo Paciente (Frontend React)
⏳ Módulo Doctor (Backend)
⏳ Módulo Doctor (Frontend React)
⏳ Módulo Citas (Backend)
⏳ Módulo Citas (Frontend React)
⏳ Autenticación (Spring Security + JWT)
```

---

## Notas Importantes

- **Soft Delete**: No se elimina físicamente ningún registro. Se usa `activo = false`.
- **`@SQLRestriction`**: Filtra automáticamente todos los `findAll()`, `findById()`, etc. Para ver inactivos se usa `@Query` nativa.
- **Validaciones**: Se hacen en el DTO con anotaciones (`@NotBlank`, `@Email`, `@Past`, etc.) y en el Service para reglas de negocio (cédula duplicada).
- **Errores**: Todos los errores retornan JSON estructurado con `timestamp`, `status`, `error` y `mensaje`.
