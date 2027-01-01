# Entrega: API REST del Catálogo de Videojuegos

!!! danger "📁 Entrega Final"
    Esta es la **entrega final conjunta de las Unidades 4 y 5**: la Práctica 5 de la UD4 (Catálogo de videojuegos con ORM) más la API REST de esta unidad. La API debe arrancar sin errores y superar las pruebas de Postman para poder ser calificada.

## 🎯 Proyecto final: API REST del Catálogo de Videojuegos

!!! warning "🎯 Proyecto final: API REST del Catálogo de Videojuegos"

    A lo largo de la UD4 has construido el **Catálogo de videojuegos** con **Exposed**: cuatro tablas relacionadas (`videojuegos`, `usuarios`, `listas` y `listas_videojuegos`) y sus DAOs. En esta unidad has aprendido a construir una API REST con **Ktor** siguiendo el modelo de ejemplo `Usuarios`.

    En esta entrega final **expones tu catálogo como un servicio web**: en lugar de un menú de consola, el catálogo pasa a ser accesible mediante peticiones HTTP, con las rutas de escritura protegidas por sesión.

    !!! warning "Requisito imprescindible"
        No debe existir ningún rastro de los ejemplos del profesor (la clase `UsuarioDTO`, ni el objeto `Usuarios` con columnas `mail`, `nombre` y `fechaRegistro` usados en los ejercicios de la unidad). La entrega contendrá únicamente los archivos de **tu proyecto**: tus esquemas, tus DAOs, tus DTOs, tus servicios, tus rutas y tu configuración.

    ### Punto de partida

    Parte del proyecto de la **Práctica 5 de la UD4** (tus cuatro tablas, tus esquemas y tus DAOs) y adáptalo a la arquitectura de un proyecto Ktor. Las reglas de la UD4 se mantienen:

    * Las relaciones se implementan con `reference` de Exposed.
    * `anyadirALista` sigue usando **transacción explícita**.
    * Al eliminar un usuario debes respetar la integridad referencial (eliminar antes sus listas o configurar la FK con `ON DELETE CASCADE`).

    **Cambio en la tabla `usuarios`:** para poder iniciar sesión, añade la columna `password`. Esta columna **nunca** debe aparecer en las respuestas JSON de la API.

    La BD debe seguir **poblada** con al menos 5 videojuegos, 3 usuarios (con contraseña) y 3 listas.

    ### Arquitectura por capas

    Organiza el proyecto en los seis paquetes vistos en la unidad:

    ```text
    src/main/kotlin/com/tu.proyecto/
    ├── core/        → ConexionBD.kt
    ├── data/        → Esquemas (Videojuegos, Usuarios, Listas, ListasVideojuegos) + DAOs
    ├── domain/      → DTOs serializables, UserSession, LoginRequest
    ├── services/    → Lógica de negocio (validaciones, reglas)
    ├── routes/      → Endpoints Ktor (uno por entidad + auth)
    ├── plugins/     → Serialization, Routing, Security
    └── Application.kt
    ```

    * Las **rutas** solo reciben la petición y responden: nunca acceden directamente al DAO.
    * Los **servicios** contienen las validaciones (nota entre 0.0 y 10.0, usuario existente al crear una lista, etc.).
    * Los **DTOs** son el contrato de la API: no se exponen directamente las tablas.

    ### Endpoints obligatorios

    #### Videojuegos

    | Método | Ruta | Descripción | Acceso |
    | :---: | :--- | :--- | :---: |
    | GET | `/videojuegos` | Lista todos los videojuegos. Admite el parámetro opcional `?genero=` para filtrar. | Público |
    | GET | `/videojuegos/{id}` | Devuelve un videojuego por ID. | Público |
    | GET | `/videojuegos/top3` | Devuelve los 3 videojuegos con mejor nota. | Público |
    | POST | `/videojuegos` | Crea un videojuego. | Protegido |
    | PUT | `/videojuegos/{id}` | Modifica un videojuego existente. | Protegido |
    | DELETE | `/videojuegos/{id}` | Elimina un videojuego. | Protegido |

    #### Usuarios

    | Método | Ruta | Descripción | Acceso |
    | :---: | :--- | :--- | :---: |
    | POST | `/usuarios` | Crea un usuario. | Protegido |
    | DELETE | `/usuarios/{id}` | Elimina un usuario (y sus listas). | Protegido |

    #### Listas

    | Método | Ruta | Descripción | Acceso |
    | :---: | :--- | :--- | :---: |
    | POST | `/listas` | Crea una lista asociada a un usuario (recibe `nombre` e `idUsuario`). | Protegido |
    | DELETE | `/listas/{id}` | Elimina una lista. | Protegido |
    | POST | `/listas/{idLista}/videojuegos/{idVideojuego}` | Añade un videojuego a una lista (usa la transacción). | Protegido |
    | GET | `/listas/{id}/videojuegos` | Devuelve los videojuegos de una lista (JOIN). | Público |

    #### Autenticación

    | Método | Ruta | Descripción | Acceso |
    | :---: | :--- | :--- | :---: |
    | POST | `/auth/login` | Inicia sesión con `mail` y `password` de un usuario de la tabla `usuarios`. | Público |
    | POST | `/auth/logout` | Cierra la sesión. | Público |

    !!! info "Códigos de estado esperados"
        Tu API debe responder con los códigos adecuados en cada caso: **200** (OK), **201** (creado), **400** (datos inválidos, por ejemplo una nota fuera de rango), **401** (sin sesión), **404** (recurso inexistente, por ejemplo un usuario que no existe al crear una lista) y **409** (conflicto, por ejemplo un videojuego ya incluido en la lista).

    ### Seguridad y sesiones

    * Implementa **Session Authentication** como en la unidad (`UserSession`, `LoginRequest` y plugin `Security`).
    * Las rutas de escritura (POST, PUT, DELETE) se protegen con `authenticate("auth-session")`.
    * Las rutas de lectura (GET) son públicas.
    * El login valida el `mail` y la `password` contra la tabla `usuarios`.

    !!! note "Nota sobre las contraseñas"
        En esta unidad la contraseña se compara en texto plano con fines didácticos. En una aplicación real se almacenaría un *hash*, nunca la contraseña original.

    ### Despliegue

    * Configura Gradle para generar el ejecutable con `buildFatJar`.
    * El JAR debe arrancar de forma independiente y conectar con tu BD MySQL.

    ### Documentación: el fichero `README.md`

    Tu repositorio debe incluir un `README.md` con al menos estas secciones:

    * **Nombre del proyecto y breve descripción**.
    * **Instrucciones de ejecución**: requisitos (JDK, MySQL), cómo crear la BD (script SQL con `CREATE TABLE` e `INSERT`), cómo configurar la conexión y cómo arrancar la API.
    * **Tabla de endpoints**: método, URL, descripción y si requiere sesión.
    * **Ejemplos de JSON** de petición y respuesta para cada endpoint que reciba o devuelva datos.
    * **Códigos de estado** utilizados por la API.
    * **Decisiones de diseño** (opcional pero recomendado): ¿qué campos tiene `usuarios`? ¿cómo gestionas la eliminación de un usuario con listas? ¿qué validaciones has puesto en la capa de servicio?

    Puedes usar como referencia la [guía de documentación de APIs en Markdown](https://andros.dev/blog/e6a134c6/ejemplo-en-markdown-de-como-documentar-una-api/).

    ### Pruebas con Postman

    Exporta una **colección de Postman** (`.json`) que incluya, como mínimo:

    1. Una petición por cada endpoint de las tablas anteriores.
    2. Un intento de operación protegida **sin sesión** (debe devolver 401).
    3. El login, una operación protegida **con sesión** (debe devolver 200 o 201) y el logout.
    4. Al menos un caso de error por cada código 400, 404 y 409.

    ### 🎯 Criterios de Entrega

    | # | Entregable | Descripción |
    | :---: | :--- | :--- |
    | 1 | **Proyecto Ktor** | Código fuente en repositorio o carpeta comprimida, con la arquitectura por capas. |
    | 2 | **Script SQL** | Esquema completo e inserción de datos para recrear la BD en cualquier entorno. |
    | 3 | **README.md** | Documentación completa de la API. |
    | 4 | **Colección de Postman** | Fichero `.json` exportado con todas las pruebas. |
    | 5 | **Demostración** | Verificación en vivo de los endpoints principales. |
