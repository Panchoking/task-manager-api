# Task Manager API

API REST para la gestión de tareas desarrollada con Spring Boot, PostgreSQL, Spring Data JPA y Swagger/OpenAPI.

## Características

* Crear tareas.
* Obtener listado de tareas.
* Editar tareas existentes.
* Eliminar tareas.
* Marcar tareas como completadas.
* Filtrar tareas por estado (completadas o pendientes).
* Documentación interactiva mediante Swagger.

## Tecnologías Utilizadas

* Java 21
* Spring Boot 3
* Spring Data JPA
* PostgreSQL
* Maven
* Swagger / OpenAPI
* Lombok

## Arquitectura

El proyecto sigue una arquitectura por capas:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
PostgreSQL
```

Estructura principal:

```text
src/main/java/com/francisco/taskmanagerapi
│
├── controller
├── service
├── repository
├── entity
├── dto
└── TaskManagerApiApplication
```

## Configuración

### 1. Crear la base de datos

```sql
CREATE DATABASE task_manager;
```

### 2. Configurar conexión

Editar el archivo:

```properties
src/main/resources/application.properties
```

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/task_manager
spring.datasource.username=postgres
spring.datasource.password=TU_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### 3. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

o ejecutar la clase:

```text
TaskManagerApiApplication.java
```

## Endpoints

| Método | Endpoint                   | Descripción                      |
| ------ | -------------------------- | -------------------------------- |
| POST   | /api/tasks                 | Crear una tarea                  |
| GET    | /api/tasks                 | Obtener todas las tareas         |
| GET    | /api/tasks?completed=true  | Obtener tareas completadas       |
| GET    | /api/tasks?completed=false | Obtener tareas pendientes        |
| PUT    | /api/tasks/{id}            | Actualizar una tarea             |
| PATCH  | /api/tasks/{id}/complete   | Marcar una tarea como completada |
| DELETE | /api/tasks/{id}            | Eliminar una tarea               |

## Ejemplo de Creación

**POST /api/tasks**

```json
{
  "title": "Aprender Spring Boot",
  "description": "Desarrollar una API REST",
  "completed": false
}
```

## Documentación Swagger

Una vez iniciada la aplicación, la documentación interactiva está disponible en:

```text
http://localhost:8080/swagger-ui/index.html
```

Desde Swagger es posible probar todos los endpoints sin utilizar herramientas externas como Postman.

## Objetivo del Proyecto

Este proyecto fue desarrollado con fines de aprendizaje y portafolio para demostrar conocimientos en desarrollo backend con Java, Spring Boot, APIs REST, persistencia de datos con PostgreSQL y documentación de servicios mediante Swagger.
