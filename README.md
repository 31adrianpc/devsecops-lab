# devsecops-lab

API REST de tareas usada como laboratorio de un pipeline DevSecOps.

## Requisitos

- Java 21 (Maven no hace falta: lo descarga `./mvnw`)

## Correr la app

```bash
./mvnw spring-boot:run
```

Queda disponible en <http://localhost:8080>. La versión se toma de la variable `APP_VERSION` (por defecto `0.1.0`):

```bash
APP_VERSION=1.0.0 ./mvnw spring-boot:run
```

## Correr las pruebas

```bash
./mvnw test
```

## Endpoints

| Método | Ruta | Respuestas |
|---|---|---|
| GET | `/tasks` | 200 |
| POST | `/tasks` | 201, 400 si `title` está vacío |
| GET | `/tasks/{id}` | 200, 404 si no existe |
| DELETE | `/tasks/{id}` | 204, 404 si no existe |
| GET | `/actuator/health` | 200 |

```bash
curl -i -X POST localhost:8080/tasks -H 'Content-Type: application/json' -d '{"title": "Aprender DevSecOps"}'
```

## Endpoints

| Método | Ruta | Descripción |
|---|---|---|
| GET | /tasks | Lista todas las tareas |
| POST | /tasks | Crea una tarea |
| GET | /tasks/{id} | Obtiene una tarea por id |
| DELETE | /tasks/{id} | Elimina una tarea |
| GET | /actuator/health | Estado de la aplicación |

### Códigos de respuesta

| Código | Cuándo |
|---|---|
| 200 | Consulta exitosa |
| 201 | Tarea creada |
| 400 | El título está vacío |
| 404 | La tarea no existe |

## Desarrollo local

Instala los hooks una vez después de clonar:

    pipx install pre-commit
    pre-commit install
