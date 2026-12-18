# devsecops-lab

API mínima de tareas con Spring Boot. Los datos se guardan en memoria: se pierden al reiniciar la app.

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
