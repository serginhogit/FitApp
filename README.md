# FitApp

Aplicación web diseñada para monitorizar la alimentación diaria con el objetivo de ofrecer al usuario una visión clara de su dieta y ayudarle a mantener hábitos más saludables.

---

## Características principales

- **Gestión de usuarios y modo invitado:** Permite registrar cuentas para sincronizar datos físicos (`edad`, `peso`, `altura`) y rutinas, además de contemplar el acceso sin registro en modo invitado.
- **Catálogo colaborativo de alimentos:**
  - Los **administradores** pueden añadir, editar, aprobar y eliminar alimentos directamente en el catálogo principal.
  - Los **usuarios** pueden proponer nuevos alimentos, los cuales quedan en estado pendiente (`aprobado = false`) hasta que un administrador los valide para que aparezcan en las búsquedas públicas.
- **API RESTful:** Comunicación desacoplada entre la interfaz web y el servidor mediante peticiones HTTP en formato JSON.

---

## Stack tecnológico

- **Backend:** Kotlin + Spring Boot (Spring Web, Spring Data JPA)
- **Gestor de dependencias:** Gradle (Kotlin DSL)
- **Base de datos:** PostgreSQL (organizada en esquemas independientes: `usuarios` y `fitapp`)
- **Frontend:** HTML5, CSS3 y JavaScript (Fetch API)

---

## Arquitectura del proyecto

El código fuente sigue una estructura modular organizada por dominios (*package-by-feature*):

```text
src/main/
├── kotlin/prade/fitapp/
│   ├── alimentos/          # Entidad, repositorio, servicio, API REST y vistas de alimentos
│   ├── usuarios/           # Entidad, repositorio, servicio, API REST y vistas de acceso/registro
│   └── common/config/      # Configuración general y definición de esquemas de BBDD
└── resources/
    ├── templates/          # Vistas HTML (sesion.html, registro.html, etc.)
    └── static/             # Hojas de estilo (css/) y lógica cliente (js/)
```

---

## Base de datos (PostgreSQL)

La persistencia se divide en dos esquemas principales dentro de PostgreSQL:

1. **Esquema `usuarios` (`usuarios.usuarios`):**
   - Almacena la información de las cuentas registradas (`id` en formato `UUID`, `fecha_registro`, `correo`, `nombre`, `apellido1`, `apellido2`, `edad`, `peso`, `altura`).
   - *Política de eliminación:* Contempla un periodo de retención temporal de 30 días antes del borrado definitivo de los datos del usuario.
2. **Esquema `fitapp` (`fitapp.alimentos`):**
   - Almacena los alimentos (`id` autoincremental, `nombre`, `calorias`, `tipo`, `aprobado`, `usuario_id`).
   - Filtra automáticamente los registros aprobados para las búsquedas generales y mantiene aislados los pendientes de revisión.

---

## Endpoints de la API REST

### Usuarios (`/api/v1/usuarios`)

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| `GET` | `/api/v1/usuarios` | Obtiene el listado de usuarios registrados. |
| `GET` | `/api/v1/usuarios/{id}` | Obtiene los datos de un usuario por su `UUID`. |
| `POST` | `/api/v1/usuarios` | Registra un nuevo usuario en la base de datos. |
| `PUT` | `/api/v1/usuarios/{id}` | Actualiza los datos físicos o personales de un usuario. |
| `DELETE` | `/api/v1/usuarios/{id}` | Solicita la baja y eliminación de un usuario. |

### Alimentos (`/api/v1/alimentos`)

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| `GET` | `/api/v1/alimentos?buscar={texto}` | Lista los alimentos aprobados (permite filtrar por nombre). |
| `GET` | `/api/v1/alimentos/pendientes` | Lista los alimentos propuestos pendientes de aprobación. |
| `GET` | `/api/v1/alimentos/{id}` | Consulta un alimento concreto por su `ID`. |
| `POST` | `/api/v1/alimentos?admin={bool}` | Crea un alimento (queda aprobado si `admin=true` o pendiente si es `false`). |
| `PUT` | `/api/v1/alimentos/{id}` | Modifica los datos de un alimento existente. |
| `PATCH` | `/api/v1/alimentos/{id}/aprobar` | Aprueba un alimento pendiente para incorporarlo al catálogo. |
| `DELETE` | `/api/v1/alimentos/{id}` | Elimina un alimento de la base de datos. |

---

## Instalación y ejecución local

1. **Clonar el repositorio:**
   ```bash
   git clone <url-del-repositorio>
   cd FitApp
   ```

2. **Configurar la base de datos:**
   Asegúrate de tener PostgreSQL en ejecución y crea los esquemas necesarios:
   ```sql
   CREATE SCHEMA IF NOT EXISTS usuarios;
   CREATE SCHEMA IF NOT EXISTS fitapp;
   ```
   Configura las credenciales de conexión en `src/main/resources/application.yaml` (o mediante variables de entorno).

3. **Ejecutar la aplicación:**
   ```bash
   ./gradlew bootRun
   ```

4. **Acceder desde el navegador:**
   - Inicio de sesión: `http://localhost:8080/sesion`
   - Registro de usuario: `http://localhost:8080/registro`

---

## Flujo de trabajo en Git

- `main`: Rama estable con versiones funcionales listas para entrega.
- `develop`: Rama principal de integración donde se unifican las nuevas características (`feat/*`) y correcciones (`fix/*`) antes de pasar a `main`.
