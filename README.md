# AgroConecta API

AgroConecta es una plataforma digital para apoyar a pequeños productores agrícolas. Facilita la comercialización de sus cosechas y los conecta directamente con consumidores, restaurantes, mercados y tiendas, sin depender de intermediarios.

Esta es la **API REST** del sistema, hecha con **Spring Boot**. Está conectada a **PostgreSQL en Neon**, tiene autenticación con **JWT** y **roles**, y se publica en **Render**. La consume el frontend en Vercel.

## Integrantes del equipo
* Zahid Serna Cebrero
* Yerik Ian Lugo Vasquez
* Andrey Edryhu Trujillo Gonzalez

## Enlaces
* **API publicada en Render:** `https://PENDIENTE.onrender.com` *(actualizar con la URL real)*
* **Frontend (Vercel):** `https://PENDIENTE.vercel.app` *(actualizar con la URL real)*
* **Repositorio del frontend:** https://github.com/tgandrey199-png/AgroConecta

## Tecnologías
* Java 17 + Spring Boot 3.3 (Web, JDBC, Validation)
* JdbcTemplate (consultas SQL con parámetros `?`)
* PostgreSQL en Neon
* BCrypt (`spring-security-crypto`) para las contraseñas
* JWT (`com.auth0:java-jwt`) para la autenticación
* Docker + Render para el despliegue

## Organización del código
```
src/main/java/com/example/productores_agricolas
├── controllers/    Reciben la petición y regresan la respuesta (sin lógica)
├── services/       Reglas y validaciones (404 si no existe, fechas, categorías...)
├── repositories/   Consultas SQL con JdbcTemplate (los valores siempre con ?)
├── dto/            Lo que entra (con @Valid) y lo que sale (sin contraseña)
├── models/         Registros que regresa la API
├── security/       JWT: interceptor (401), @RequiereRol (403), CORS
└── errors/         Manejador global: todos los errores responden { "message": "..." }
sql/                Scripts de la base de datos
postman/            Colección de Postman para probar la API
```

## Roles y permisos
| Rol | Qué puede hacer |
|---|---|
| **admin** | Todo: ver usuarios, crear, editar y eliminar productos, cultivos y pedidos |
| **Agricultores** | Consultar productos y pedidos; **registrar y editar cultivos** |
| **Compradores** | Consultar productos y cultivos; **crear y editar pedidos** |

* Quien se registra sin indicar un rol queda como **Agricultores**. También puede registrarse como **Compradores**.
* Nadie puede registrarse como **admin**. Un admin se asigna desde la base de datos (ver `sql/01_autenticacion.sql`).

## Endpoints
Todas las rutas `/api/**` piden el header `Authorization: Bearer <token>`, **excepto** las marcadas como públicas.

### Salud (públicas)
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/health` | La API está funcionando |
| GET | `/api/health/db` | La conexión con la base de datos funciona |

### Autenticación
| Método | Ruta | Acceso | Body |
|---|---|---|---|
| POST | `/api/auth/registro` | Pública | `{ "name", "email", "password", "role"? }` |
| POST | `/api/auth/login` | Pública | `{ "email", "password" }` → `{ "token", "user" }` |
| GET | `/api/auth/yo` | Con token | Regresa el usuario del token |

### Usuarios
| Método | Ruta | Acceso |
|---|---|---|
| GET | `/api/usuarios` | admin |
| GET | `/api/usuarios/{id}` | admin |

### Productos
| Método | Ruta | Acceso |
|---|---|---|
| GET | `/api/productos` | Con token |
| GET | `/api/productos/{id}` | Con token |
| POST | `/api/productos` | admin |
| PUT | `/api/productos/{id}` | admin |
| DELETE | `/api/productos/{id}` | admin |

### Cultivos
| Método | Ruta | Acceso |
|---|---|---|
| GET | `/api/cultivos` | Con token |
| GET | `/api/cultivos/{id}` | Con token |
| POST | `/api/cultivos` | admin, Agricultores |
| PUT | `/api/cultivos/{id}` | admin, Agricultores |
| DELETE | `/api/cultivos/{id}` | admin |

### Pedidos
| Método | Ruta | Acceso |
|---|---|---|
| GET | `/api/pedidos` | Con token |
| GET | `/api/pedidos/{id}` | Con token |
| POST | `/api/pedidos` | admin, Compradores |
| PUT | `/api/pedidos/{id}` | admin, Compradores |
| DELETE | `/api/pedidos/{id}` | admin |

> Las rutas también aceptan el nombre de la tabla como lo usa el frontend: `/api/Productos`, `/api/Cultivos`, `/api/Pedidos` y `/api/Usuario`.

**Ejemplo para crear un producto** (`POST /api/productos`):
```json
{
  "Nombre_producto": "Chile poblano",
  "Descripcion": "Chile poblano fresco",
  "Unidad_medida": "kg",
  "Temporada_produccion": "Verano",
  "IDCategoria": 3
}
```

### Respuestas de error
Todos los errores responden `{ "message": "..." }`:

| Código | Cuándo |
|---|---|
| 400 | Datos inválidos (campo obligatorio vacío, JSON mal formado, categoría inexistente...) |
| 401 | Sin token, token inválido o vencido, o contraseña incorrecta |
| 403 | El rol del usuario no tiene permiso para esa acción |
| 404 | El registro o la ruta no existe |
| 409 | Ya existe una cuenta con ese email |

## Variables de entorno
| Variable | Descripción | Ejemplo |
|---|---|---|
| `DB_URL` | URL JDBC de Neon | `jdbc:postgresql://ep-xxx.neon.tech/neondb?sslmode=require&stringtype=unspecified` |
| `DB_USER` | Usuario de la base de datos | `neondb_owner` |
| `DB_PASSWORD` | Contraseña de la base de datos | *(secreta)* |
| `JWT_SECRET` | Clave para firmar los tokens (mínimo 32 caracteres) | *(secreta)* |
| `CORS_ORIGENES` | URL(s) del frontend, separadas por coma. Localhost siempre se acepta | `https://agroconecta.vercel.app` |
| `JWT_EXPIRACION_HORAS` | *(opcional)* Horas de vida del token | `8` |

El archivo `.env` **no se sube a GitHub**. Se usa `.env.example` como plantilla.

## Cómo correrlo en local
1. Tener **Java 17** instalado.
2. Crear las tablas en Neon (SQL Editor), en este orden:
   * `sql/01_autenticacion.sql`
   * `sql/02_modulos.sql`
   * `sql/03_datos_prueba.sql` (opcional, solo en una base vacía)
3. Copiar `.env.example` como `.env` y poner los datos reales.
4. Ejecutar:
   ```bash
   ./gradlew bootRun
   ```
   En Windows: `gradlew.bat bootRun`.
5. Probar con `http://localhost:8080/api/health`.

## Despliegue en Render
1. **New → Web Service** → conectar este repositorio → rama **`main`** → Runtime **Docker**.
2. En **Environment**, agregar `DB_URL`, `DB_USER`, `DB_PASSWORD`, `JWT_SECRET` y `CORS_ORIGENES`.
3. Al terminar el deploy, probar `https://<servicio>.onrender.com/api/health` y `/api/health/db`.

## Usuarios de prueba
| Rol | Correo | Contraseña |
|---|---|---|
| admin | `admin@agro.com` | *(se entrega en Brightspace)* |
| Agricultores | `agricultor@agro.com` | *(se entrega en Brightspace)* |
| Compradores | `comprador@agro.com` | *(se entrega en Brightspace)* |

## Flujo de trabajo en Git
* `main`: versión publicada (Render despliega esta rama).
* `develop`: integración del trabajo.
* Ramas `feature/…`, `fix/…` y `docs/…` que salen de `develop` y regresan por pull request aprobado por otro integrante.
* Commits con el formato `tipo: descripción` (por ejemplo `feat: agrega crud de productos`).
