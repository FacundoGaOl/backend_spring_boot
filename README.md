# KakureAnime — Backend (Spring Boot API)

Este repositorio contiene la API REST y la lógica de persistencia para **KakureAnime**. Este sistema centraliza la gestión de un catálogo de anime, proporcionando una base de datos real y escalable que sustituye al antiguo entorno de pruebas.

Conecta directamente con el [Frontend de React](https://github.com/FacundoGaOl/kakureAnime).

---

## Stack Tecnológico

* **Lenguaje:** Java 17/21
* **Framework:** Spring Boot 3.x
* **Persistencia:** Spring Data JPA + Hibernate
* **Base de Datos:** MySQL 8.0
* **CORS:** Configurado para `http://localhost:5173` (Vite).

---

## API Endpoints Documentation

La API se despliega en `http://localhost:8080`.

| Método | Endpoint | Cuerpo (JSON) | Respuesta | Descripción |
| :--- | :--- | :--- | :--- | :--- |
| **GET** | `/movies` | N/A | `200 OK` | Lista completa de películas. |
| **GET** | `/movies/{id}` | N/A | `302 FOUND` | Busca una película por ID. |
| **GET** | `/movie/ASC` | N/A | `200 OK` | Lista ordenada por título (A-Z). |
| **POST** | `/movies` | Objeto Movie | `200 OK` | Registra una nueva película. |
| **PUT** | `/movies/{id}` | Objeto Movie | `200 OK` | Actualiza una película existente. |
| **DELETE** | `/movies/{id}` | N/A | `200 OK` | Elimina una película por ID. |

---

## Arquitectura del Proyecto

El backend implementa una **arquitectura en capas** para garantizar la separación de responsabilidades:

1. **Capa de Modelo (`model`)**: Define la entidad `Movie` y su mapeo con las tablas de MySQL mediante JPA.
2. **Capa de Repositorio (`repository`)**: Interfaz `MovieRepository` que hereda de `JpaRepository`, gestionando las consultas SQL de forma automática.
3. **Capa de Servicio (`service`)**: Contiene la lógica de negocio, como el procesamiento de actualizaciones y búsquedas personalizadas.
4. **Capa de Controlador (`controller`)**: Expone los endpoints REST y gestiona la comunicación con el cliente React.

---

## Instalación y Ejecución

1. **Base de Datos**: Crea el esquema `kakure_anime_spring` en tu MySQL local.
2. **Configuración**: Revisa las credenciales en `src/main/resources/application.properties`.
   - `spring.datasource.username=root`
   - `spring.datasource.password=root`
3. **Arranque**: Ejecuta la clase principal `BackendSpringBootApplication` desde tu IDE.

---

## Equipo y Roles

En este repositorio ha sido realizado por **Facundo Garavagalia** pero el front se realizo junto a:
* **David Navarro Oliver** — Scrum Master y coordinación
* **Maria Pérez Otero** — Product Owner y requisitos
* **Javier Galvañ** — Frontend development
---

> [!IMPORTANT]
> **Relación con el Frontend:** Todas las peticiones desde el frontend deben apuntar a `http://localhost:8080`. Si cambias el puerto del backend, asegúrate de actualizar la URL en los servicios de Axios.
