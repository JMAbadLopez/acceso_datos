# Entrega: Catálogo de Videojuegos con ORM

!!! danger "📁 Entrega Final"
    Esta es la entrega definitiva de la UD4. El proyecto debe ejecutarse sin errores para poder ser calificado.

## 🎯 Proyecto final: Catálogo de Videojuegos con Exposed

!!! warning "🎯 Proyecto final: Catálogo de Videojuegos con Exposed"

    A lo largo de las prácticas has construido una aplicación de gestión de un catálogo de videojuegos usando **Kotlin Exposed** como ORM. Has definido esquemas como objetos Kotlin, implementado operaciones CRUD dentro de transacciones y realizado consultas con filtros y ordenación.

    En esta entrega final integras todo lo construido y lo amplías con una nueva entidad: **el Usuario**. Las listas de videojuegos ya no son anónimas, sino que pertenecen a un usuario concreto.

    !!! warning "Requisito imprescindible"
        No debe existir ningún rastro de los ejemplos del profesor (la clase `UsuarioDTO`, ni el objeto `Usuarios` con columnas `mail`, `nombre` y `fechaRegistro` usados en los ejercicios de la unidad). La entrega contendrá únicamente los archivos de **tu proyecto**: `ConexionBD.kt`, tus esquemas (`object`), tus DAOs y `Main.kt`.

    ### Base de Datos (MySQL)

    El proyecto trabaja ahora con **cuatro tablas** relacionadas, definidas como objetos Kotlin (`object ... : Table(...)`):

    * `videojuegos` — esquema `Videojuegos`.
    * `usuarios` — esquema `Usuarios` ← nueva.
    * `listas` — esquema `Listas`. Debe incluir una **referencia (`reference`)** hacia `usuarios`, de forma que cada lista pertenezca a un usuario.
    * `listas_videojuegos` — tabla intermedia entre `listas` y `videojuegos`, esquema `ListasVideojuegos`.

    Todas las relaciones deben estar implementadas mediante **referencias (`reference`)** de Exposed, que gestionan automáticamente las **Claves Primarias (PK)** y **Claves Foráneas (FK)**. Deberás diseñar la tabla `usuarios` y modificar `Listas` para incluir la referencia. **El diseño del esquema es parte de la entrega**: no se proporciona el código.

    La base de datos debe estar **poblada** con al menos 5 videojuegos, 3 usuarios y 3 listas (cada una asignada a un usuario diferente).

    ### Estructura del Código (Kotlin)

    * **`ConexionBD.kt`**: configurado para MySQL, usando las dependencias de Exposed. Incluye `fun connect()` y `fun testConnection()`.

    * **Esquemas** (un archivo por tabla en `schemas/`):
        * `Videojuegos.kt` — `object Videojuegos : Table("videojuegos")` con columnas `id`, `titulo`, `genero`, `anio`, `nota`.
        * `Usuarios.kt` — `object Usuarios : Table("usuarios")` ← nuevo. Diseña sus columnas.
        * `Listas.kt` — `object Listas : Table("listas")` con columnas `id`, `nombre` y una **referencia** al `id` de `Usuarios`.
        * `ListasVideojuegos.kt` — `object ListasVideojuegos : Table("listas_videojuegos")` con referencias a `Videojuegos` y `Listas`.

    * **Data classes** (en `models/`):
        * `Videojuego.kt` — `data class Videojuego(val id: Int, val titulo: String, val genero: String, val anio: Int, val nota: Double)`.
        * `Usuario.kt` — `data class Usuario(...)` ← nueva. Diseña sus campos.
        * `Lista.kt` — `data class Lista(val id: Int, val nombre: String, val idUsuario: Int)` ← modificada.

    * **DAOs** (en `dao/`):
        * `VideojuegoDAO.kt` → CRUD completo + las consultas avanzadas de la Práctica 4:
            * `fun insertarVideojuego(...): Int`
            * `fun obtenerTodosLosVideojuegos(): List<Videojuego>`
            * `fun actualizarNota(id: Int, nuevaNota: Double)`
            * `fun eliminarVideojuego(id: Int)`
            * `fun filtrarPorGenero(genero: String): List<Videojuego>`
            * `fun buscarPorTitulo(fragmento: String): List<Videojuego>`
            * `fun obtenerTop3PorNota(): List<Videojuego>`
            * `fun obtenerVideojuegosDesdeAnio(anio: Int): List<Videojuego>`
        * `UsuarioDAO.kt` ← nuevo → solo `insertarUsuario` y `eliminarUsuario`.
        * `ListaDAO.kt` → la función `insertarLista` debe recibir también el `idUsuario` al que pertenece la lista:
            * `fun insertarLista(nombre: String, idUsuario: Int): Int`
            * `fun eliminarLista(id: Int)`
            * `fun anyadirALista(idLista: Int, idVideojuego: Int)` → debe usar **transacción explícita**.
            * `fun obtenerVideojuegosDeUnaLista(idLista: Int): List<Videojuego>` → JOIN entre `ListasVideojuegos` y `Videojuegos`.

    ### Aplicación Principal (`Main.kt`)

    El `main` presenta un menú dividido en tres bloques que demuestra que toda la funcionalidad está operativa:

    ```text
    ===== CATÁLOGO DE VIDEOJUEGOS (ORM) =====

    --- VIDEOJUEGOS ---
    1. Ver todos los videojuegos
    2. Buscar videojuego por título
    3. Filtrar por género
    4. Top 3 por nota
    5. Añadir videojuego
    6. Actualizar nota
    7. Eliminar videojuego

    --- USUARIOS ---
    8. Crear usuario
    9. Eliminar usuario

    --- LISTAS ---
    10. Crear lista
    11. Eliminar lista
    12. Añadir videojuego a una lista
    13. Ver videojuegos de una lista

    0. Salir
    ==========================================

    Escoge una opción:
    ```

    !!! info "Notas sobre el bloque USUARIOS y LISTAS"
        - Al **crear una lista** (opción 10), el programa debe pedir también el ID del usuario al que pertenece. Si el usuario no existe, no se creará la lista.
        - **Añadir un videojuego a una lista** (opción 12) debe usar `anyadirALista(idLista, idVideojuego)`, que internamente envuelve la inserción en `transaction { }`.
        - Al **eliminar un usuario** (opción 9), ten en cuenta la integridad referencial: si ese usuario tiene listas asociadas, deberás eliminarlas antes (o configurar la FK con `ON DELETE CASCADE`).
        - **Ver videojuegos de una lista** (opción 13) debe realizar el JOIN con `obtenerVideojuegosDeUnaLista(idLista)`.

    ### Documentación: El Fichero LEEME.md

    Tu proyecto debe incluir un fichero `LEEME.md` con al menos estas secciones:

    * **Nombre del proyecto y breve descripción**.
    * **Esquemas de Base de Datos**: nombres de tablas, columnas y relaciones (FK). Incluye el diagrama ER o describe las relaciones.
    * **Instrucciones de Ejecución**: requisitos (JDK, MySQL), cómo configurar la conexión en `ConexionBD.kt` y cómo ejecutar.
    * **Decisiones de Diseño** (Opcional pero Recomendado): ¿qué campos tiene la tabla `usuarios`? ¿cómo has gestionado la integridad referencial al eliminar un usuario?

    ### Criterios de Evaluación

    | Criterio | Puntos |
    |---|---|
    | Esquemas Exposed correctos (`Videojuegos`, `Usuarios`, `Listas` con FK, `ListasVideojuegos`) | 2 |
    | CRUD completo de `VideojuegoDAO` | 2 |
    | Consultas avanzadas en `VideojuegoDAO` (filtros, top 3, año) | 2 |
    | `UsuarioDAO` con insertar y eliminar | 1 |
    | `ListaDAO` con JOIN, transacción en `anyadirALista` y `idUsuario` en `insertarLista` | 2 |
    | Menú funcional en `Main.kt` (3 bloques) | 0,5 |
    | `LEEME.md` completo | 0,5 |
    | **Total** | **10** |
