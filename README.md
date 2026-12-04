# ReparaTec API

API REST de **ReparaTec**, una plataforma para recuperar, reparar y donar equipos tecnológicos
(computadoras, tabletas y teléfonos). Empresas y ciudadanos registran donaciones, los técnicos diagnostican
y reparan los equipos, y los beneficiarios solicitan uno y lo evalúan.

Construida con **Spring Boot** y Gradle. Guarda los datos en **PostgreSQL (Neon)** con `JdbcTemplate`,
usa **JWT** para iniciar sesión y **BCrypt** para las contraseñas, y está publicada en **Render** con Docker.

## Enlaces

| | Dirección |
| --- | --- |
| API publicada (Render) | https://reparatec.onrender.com |
| Comprobar que funciona | https://reparatec.onrender.com/api/health y https://reparatec.onrender.com/api/health/db |
| Frontend (Vercel) | https://parcial-3-olive.vercel.app/ |
| Repositorio del frontend | https://github.com/macpataletonikmegustasmash-png/Parcial-3 |

## Integrantes

- Manuel Rodríguez Moran
- Marco Patricio Gutiérrez Amor

## Cómo está organizado

Dentro de `src/main/java/com/example/parcial3`:

```
Petición → Controller → Service → Repository → Base de datos (Neon)
```

| Paquete | Qué contiene |
| --- | --- |
| `controllers` | Solo reciben la petición y regresan la respuesta. |
| `services` | Las reglas: 404 si el registro no existe, 400 si una llave foránea no existe, las reglas de Usuarios. Heredan de `ServicioBase`, que tiene `exigir` (400) y `exigirExiste` (404). |
| `repositories` | Las consultas SQL con `JdbcTemplate`. Los valores siempre van con `?`, nunca concatenados. Un `RowMapper` convierte cada fila en un objeto. |
| `models` | Un `record` por tabla, con los mismos nombres de columna. La llave primaria se llama `id`; las foráneas salen en el JSON como la columna (`@JsonProperty("ID_donacion")`). |
| `dto` | Lo que entra (`CreateEquipoRequest`...) con validaciones (`@NotBlank`, `@Size`, `@Min`...) que se revisan con `@Valid`, y lo que sale del login. La contraseña nunca se regresa. |
| `security` | JWT: `AuthInterceptor` revisa el token, `@RequiereRol` limita endpoints por rol, `WebConfig` registra el interceptor y CORS. |
| `errors` | `ManejadorErrores`: todos los errores responden `{ "message": "..." }` con su código. |
| `structures` | Nuestras estructuras de datos: `DoublyLinkedList` y `LinkedQueue`. |

En la carpeta `sql` están los scripts de la base de datos: `tablas.sql` (las 16 tablas) y `datos-iniciales.sql` (5 registros por tabla).

## Autenticación y roles

| Método | Ruta | Qué hace |
| --- | --- | --- |
| POST | `/api/auth/registro` | Crea una cuenta (`name`, `email`, `password`, `role`). No permite registrar administradores. |
| POST | `/api/auth/login` | Regresa `{ token, user }`. |
| GET | `/api/auth/yo` | Regresa el usuario del token. |

- Todas las rutas `/api/**` piden `Authorization: Bearer <token>`, **menos** login, registro y health. Sin token o con un token inválido responden **401**.
- Roles: `administrador`, `tecnico`, `donador`, `beneficiario` y `voluntario`.
- **Solo `administrador`**: `/api/usuarios` y `/api/roles`. Los demás roles reciben **403**.
- **`administrador` y `tecnico`**: `GET /api/solicitudes/pendientes` y `POST /api/solicitudes/atender`.
- El resto de los módulos los puede usar cualquier usuario con sesión.

## Errores

| Código | Cuándo | Ejemplo de `message` |
| --- | --- | --- |
| 400 | Datos inválidos, llave foránea que no existe, JSON mal escrito, id que no es número | `El campo marcaEquipo es obligatorio` |
| 401 | Sin token o token inválido | `Falta el token en el header Authorization` |
| 403 | El rol no tiene permiso | |
| 404 | El registro o la ruta no existen | `No existe el equipo 999` |

## Módulos y endpoints

Cada módulo tiene **GET** (lista), **GET `/{id}`** (detalle o 404), **POST** (201 con el registro creado) y **PUT `/{id}`** (200 con el registro editado, o 404).

| Módulo | Ruta | Endpoints extra |
| --- | --- | --- |
| Usuarios (admin) | `/api/usuarios` | |
| Roles (admin) | `/api/roles` | |
| Categorías | `/api/categorias` | |
| Donadores | `/api/donadores` | |
| Donaciones | `/api/donaciones` | `GET /{id}/equipos` |
| Equipos | `/api/equipos` | `GET /{id}/historial` |
| Historial | `/api/historiales` | |
| Técnicos | `/api/tecnicos` | |
| Componentes | `/api/componentes` | |
| Diagnósticos | `/api/diagnosticos` | `GET /{id}/reparaciones` |
| Reparaciones | `/api/reparaciones` | `GET /{id}/componentes` |
| Detalle de componentes | `/api/detalle-componentes` | |
| Beneficiarios | `/api/beneficiarios` | |
| Solicitudes | `/api/solicitudes` | `GET /pendientes`, `POST /atender` |
| Asignaciones | `/api/asignaciones` | |
| Evaluaciones | `/api/evaluaciones` | |
| Health | `/api/health`, `/api/health/db` | Sin token |

## Estructuras de datos

| Estructura | Dónde se usa | Por qué |
| --- | --- | --- |
| Cola (`LinkedQueue`, con nodos) | `SolicitudService`: las solicitudes `Pendiente` se forman en orden de fecha y `POST /api/solicitudes/atender` saca la primera y la marca como `Aprobada` | Se atienden en orden de llegada (FIFO): la que lleva más tiempo esperando sale primero |
| Lista doblemente ligada (`DoublyLinkedList`, con nodos) | `HistorialService`: el historial de un equipo | La base de datos da los movimientos del más viejo al más nuevo; `insertFirst` los acomoda del más reciente al más antiguo |

Las dos tienen `toList()` para responder en JSON.

## Variables de entorno

Se leen en `application.properties`. En local van en `.env` (no se sube; usa `.env.example` como guía) y en Render, en **Environment**.

| Variable | Para qué |
| --- | --- |
| `DB_URL` | `jdbc:postgresql://…neon.tech/neondb?sslmode=require` |
| `DB_USER`, `DB_PASSWORD` | Usuario y contraseña de Neon |
| `JWT_SECRET` | Clave para firmar los tokens |
| `CORS_ORIGENES` | La URL del frontend en Vercel (en local ya se acepta `localhost`). Nunca `*` |

## Cómo correrlo

1. Copia `.env.example` como `.env` y llena tus datos.
2. Si la base de datos está vacía, corre en Neon `sql/tablas.sql`, los roles y luego `sql/datos-iniciales.sql`.
3. `gradlew.bat bootRun` (Windows) o `./gradlew bootRun`.
4. Abre http://localhost:8080/api/health

## Despliegue

`Dockerfile` (construye el jar con Gradle y lo corre con Java 17) y `.dockerignore`. Render lo publica como **Web Service con Docker** desde la rama `main`, con las variables de entorno de arriba.

## Colección de Postman

`postman/ReparaTec.postman_collection.json`. En Postman: **Import** → el archivo. Luego corre **Auth → Login administrador**, que guarda el token en la variable `{{token}}`; las demás peticiones lo usan solas. Hay una carpeta por módulo y una carpeta **Errores** con ejemplos de 400, 401, 403 y 404. Para usar la API publicada, cambia la variable `baseUrl` a `https://reparatec.onrender.com`.

## Flujo de trabajo en GitHub

`main` es la versión publicada y `develop` donde se integra. Las ramas `feature/…`, `fix/…` y `docs/…` salen de `develop` y regresan por pull request aprobado por el otro integrante. Commits con `tipo: descripción`.
