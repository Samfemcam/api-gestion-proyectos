# Gestor de Proyectos API

API REST monolítica desarrollada en **Spring Boot 4.1.2** con **MySQL** y **Spring Data JPA / Hibernate** siguiendo una arquitectura en **3 capas** (`Controller`, `Service`, `Repository`) apoyada en **DTOs** y **Converters**, documentada con **Swagger / OpenAPI** y gestionada con **GitFlow**.

---

## Tecnologías y herramientas

* **Java 25** y **Spring Boot 4.1.2** (`spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa`, `spring-boot-starter-validation`)
* **MySQL 8** (`proyectosdb`)
* **Lombok** para reducir código repetitivo en entidades, DTOs y servicios
* **SpringDoc OpenAPI (`springdoc-openapi-starter-webmvc-ui`)** para documentación interactiva y pruebas vía Swagger UI
* **Git / GitHub** con flujo de ramas **GitFlow** (`main` y `develop`)

---

## Arquitectura del proyecto

El código se organiza en paquetes por responsabilidad dentro de `com.samuel.GestorProyectos`:

* `config`: configuración general de OpenAPI / Swagger (`OpenApiConfig`).
* `controller`: controladores REST (`@RestController`) con manejo de códigos HTTP mediante `ResponseEntity` y anotaciones OpenAPI.
* `controller.dto`: objetos de transferencia de datos (`StatusDto`, `TechnologyDto`, `DeveloperDto`, `ProjectDto`, `DeveloperRankingDto`) anotados con `@Schema`.
* `controller.converter`: conversores entre entidades JPA y DTOs.


* `service` / `service.impl`: lógica de negocio, validación de existencia/referencias (`404`) y gestión transaccional (`@Transactional`).
* `persistence.model`: entidades JPA (`Status`, `Technology`, `Developer`, `Project`) mapeadas sobre las tablas de `proyectosdb`.
* `persistence.repository`: repositorios JPA (`StatusRepository`, `TechnologyRepository`, `DeveloperRepository`, `ProjectRepository`).
* `exception`: excepciones de dominio (`NotFoundException`) y manejador global (`@RestControllerAdvice`) para devolver respuestas de error limpias sin exponer trazas de Java.

---

## Base de datos (`proyectosdb`)

El esquema relacional consta de **4 entidades principales** y **2 tablas intermedias** para las relaciones `n:m`:

* **Entidades principales:** `status` (`1:n` con `projects`), `technologies`, `developers` y `projects`.
* **Tablas intermedias (`n:m`):**
* `technologies_used_in_projects` (`projects_project_id`, `technologies_tech_id`)
* `developers_worked_on_projects` (`projects_project_id`, `developers_dev_id`)



### Diagrama de relaciones

```mermaid
erDiagram
    STATUS ||--o{ PROJECTS : "1:n (status_id)"
    PROJECTS }o--o{ TECHNOLOGIES : "n:m (technologies_used_in_projects)"
    PROJECTS }o--o{ DEVELOPERS : "n:m (developers_worked_on_projects)"

```

### Ejecución del script y datos de prueba

1. Crea o prepara la base de datos `proyectosdb` ejecutando el script SQL del esquema (`proyectos_schema.sql`).
2. Configura las credenciales de conexión en `src/main/resources/application.properties` (o variables de entorno).
3. Arranca la aplicación en `http://localhost:8080` e inserta datos de prueba mediante las peticiones de la API (o desde Swagger UI) respetando el orden de dependencias: primero estados, luego tecnologías y programadores, y por último proyectos.

---

## Endpoints principales (`/api/v1`)

### Estados (`/api/v1/statuses`)

* `GET /api/v1/statuses` — Lista todos los estados (`200 OK`).
* `GET /api/v1/statuses/{id}` — Consulta un estado por ID (`200 OK` o `404 Not Found`).

### Tecnologías (`/api/v1/technologies`)

* `POST /api/v1/technologies` — Crea una tecnología (`201 Created`).
* `DELETE /api/v1/technologies/{id}` — Elimina una tecnología por ID (`204 No Content`, `404 Not Found` si no existe, o error controlado si está en uso en algún proyecto).

### Programadores (`/api/v1/developers`)

* `POST /api/v1/developers` — Crea un programador (`201 Created`).
* `DELETE /api/v1/developers/{id}` — Elimina un programador por ID (`204 No Content`, `404 Not Found` si no existe, o error controlado si está asignado a algún proyecto).

### Proyectos (`/api/v1/projects`)

* `GET /api/v1/projects` — Lista todos los proyectos con su estado, tecnologías y programadores (`200 OK`).
* `GET /api/v1/projects/{word}` — Busca proyectos cuyo nombre contenga `word` (`200 OK`).
* `POST /api/v1/projects` — Crea un proyecto asociando estado, tecnologías y programadores (`201 Created`; `404 Not Found` si alguna referencia no existe).
* `PUT /api/v1/projects/{id}` — Actualiza un proyecto y sus relaciones (`200 OK`; `404 Not Found` si el proyecto o alguna referencia no existe).
* `DELETE /api/v1/projects/{id}` — Elimina un proyecto y limpia sus vínculos en las tablas intermedias (`204 No Content`; `404 Not Found` si no existe).

### Tabla resumen y ejemplos de petición/respuesta

| Método y ruta | Descripción | Ejemplo de petición | Ejemplo de respuesta | Códigos |
| --- | --- | --- | --- | --- |
| `GET /api/v1/statuses` | Lista todos los estados | Sin cuerpo | `[{"statusId":1,"statusName":"En desarrollo"}]` | `200` |
| `GET /api/v1/statuses/{id}` | Obtiene un estado por ID | `id = 1` | `{"statusId":1,"statusName":"En desarrollo"}` | `200`, `404` |
| `POST /api/v1/technologies` | Crea una tecnología | `{"techName":"PostgreSQL"}` | `{"techId":7,"techName":"PostgreSQL"}` | `201` |
| `DELETE /api/v1/technologies/{id}` | Borra una tecnología | `id = 7` | Sin cuerpo | `204`, `404`, `409` |
| `POST /api/v1/developers` | Crea un programador | `{"devName":"Elena","devSurname":"Morales Vega","email":"elena.morales@ejemplo.com"}` | `{"devId":4,"devName":"Elena","devSurname":"Morales Vega","email":"elena.morales@ejemplo.com"}` | `201` |
| `DELETE /api/v1/developers/{id}` | Borra un programador | `id = 4` | Sin cuerpo | `204`, `404`, `409` |
| `GET /api/v1/projects` | Lista todos los proyectos | Sin cuerpo | `[{"projectId":1,"projectName":"Gestor de Proyectos DAM","statusName":"En desarrollo"}]` | `200` |
| `GET /api/v1/projects/{word}` | Busca proyectos por texto en el nombre | `word = Gestor` | `[{"projectId":1,"projectName":"Gestor de Proyectos DAM"}]` | `200` |
| `POST /api/v1/projects` | Crea un proyecto | `{"projectName":"API Reservas","statusId":2,"technologyIds":[1,2],"developerIds":[1]}` | `{"projectId":2,"projectName":"API Reservas","statusName":"En desarrollo"}` | `201`, `404` |
| `PUT /api/v1/projects/{id}` | Actualiza un proyecto | `{"projectName":"API Reservas v2","statusId":3,"technologyIds":[1],"developerIds":[1]}` | `{"projectId":2,"projectName":"API Reservas v2","statusName":"Finalizado"}` | `200`, `404` |
| `DELETE /api/v1/projects/{id}` | Borra un proyecto y sus relaciones `n:m` | `id = 2` | Sin cuerpo | `204`, `404` |

---

## Endpoints de ampliación implementados

* **`GET /api/v1/projects/status/{statusId}`**: devuelve los proyectos asociados a un estado concreto (`200 OK` o `404 Not Found` si el estado no existe).
* **`POST /api/v1/projects/{projectId}/developers/{devId}`**: asigna un programador existente a un proyecto existente (`200 OK` o `404 Not Found` si alguno no existe).
* **`GET /api/v1/developers/ranking`**: devuelve el listado de programadores con el número de proyectos en los que participan (`projectCount`), ordenado de mayor a menor e incluyendo con `0` a quienes no tienen proyectos asignados (`200 OK`).

Ejemplo de respuesta:

```json
[
  { "devId": 1, "devName": "Ana", "projectCount": 2 },
  { "devId": 2, "devName": "Carlos", "projectCount": 1 },
  { "devId": 3, "devName": "Lucía", "projectCount": 0 }
]

```

---

## Decisiones de diseño

* **Borrado de proyectos:** al eliminar un proyecto (`DELETE /api/v1/projects/{id}`), se limpian previamente sus colecciones asociadas (`technologies` y `developers`) dentro de una transacción (`@Transactional`) para eliminar las filas en las tablas intermedias antes de borrar el registro principal.
* **Borrado de tecnologías y programadores en uso:** si se intenta borrar una tecnología o un programador vinculado a algún proyecto, la restricción de clave foránea impide la eliminación y el manejador global (`@RestControllerAdvice`) devuelve una respuesta controlada (`409` / error estructurado) sin detener el servidor ni exponer trazas de Java.
* **Validación de referencias:** al crear o editar proyectos o consultar/asignar por ID, se comprueba la existencia de entidades y referencias lanzando `NotFoundException` (`404 Not Found`) cuando no existen.

---

## Documentación y pruebas con Swagger

Con la aplicación arrancada en el puerto `8080`, puedes acceder a la interfaz interactiva en:

* **Swagger UI:** `http://localhost:8080/swagger-ui.html` (o `http://localhost:8080/swagger-ui/index.html`)
* **Especificación OpenAPI JSON:** `http://localhost:8080/v3/api-docs`

---

## Flujo de trabajo con GitFlow

* **`main`**: rama estable con las versiones integradas/liberadas.
* **`develop`**: rama de integración donde se consolidan y prueban las funcionalidades antes de pasar a `main`.

Ejemplo de integración de `develop` hacia `main`:

```powershell
git checkout develop
git push origin develop
git checkout main
git pull origin main
git merge --no-ff develop -m "merge: release develop into main"
git push origin main
git checkout develop

```
