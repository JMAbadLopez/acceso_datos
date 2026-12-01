# Entrega: Catálogo de Videojuegos con ORM

!!! danger "📁 Entrega Final"
    Esta es la entrega definitiva de la UD4. El proyecto debe ejecutarse sin errores para poder ser calificado.

## 🎯 Proyecto final: Catálogo de Videojuegos con Exposed

!!! warning "🎯 Proyecto final: Catálogo de Videojuegos con Exposed"

    A lo largo de las prácticas has construido una aplicación de gestión de un catálogo de videojuegos usando **Kotlin Exposed** como ORM. Has definido esquemas como objetos Kotlin, implementado operaciones CRUD dentro de transacciones y realizado consultas con filtros y ordenación.

    En esta entrega final integras todo lo construido y lo amplías con la relación entre **listas** y **videojuegos**: cada lista agrupa varios videojuegos, y la inserción de un videojuego en una lista debe realizarse dentro de una transacción.

    !!! warning "Requisito imprescindible"
        No debe existir ningún rastro de los ejemplos del profesor (`Usuarios`, `UsuarioDTO`, etc.). La entrega contendrá únicamente los archivos de **tu proyecto**: `ConexionBD.kt`, tus esquemas (`object`), tus DAOs y `Main.kt`.

    ### Base de Datos (MySQL)

    El proyecto trabaja con **tres tablas** relacionadas, definidas como objetos Kotlin (`object ... : Table(...)`):

    * `videojuegos` — esquema `Videojuegos`.
    * `listas` — esquema `Listas`.
    * `listas_videojuegos` — tabla intermedia entre `listas` y `videojuegos`, esquema `ListasVideojuegos`.

    Todas las relaciones deben estar implementadas mediante **referencias (`reference`)** de Exposed, que gestionan automáticamente las **Claves Primarias (PK)** y **Claves Foráneas (FK)**.

    La base de datos debe estar **poblada** con al menos 5 videojuegos y 3 listas, con al menos 2 videojuegos por lista.

    ### Estructura del Código (Kotlin)

    * **`ConexionBD.kt`**: configurado para MySQL, usando las dependencias de Exposed. Incluye `fun connect()` y `fun testConnection()`.

    * **Esquemas** (un archivo por tabla en `schemas/`):
        * `Videojuegos.kt` — `object Videojuegos : Table("videojuegos")` con columnas `id`, `titulo`, `genero`, `anio`, `nota`.
        * `Listas.kt` — `object Listas : Table("listas")` con columnas `id`, `nombre`.
        * `ListasVideojuegos.kt` — `object ListasVideojuegos : Table("listas_videojuegos")` con referencias a `Videojuegos` y `Listas`.

    * **Data classes** (en `models/`):
        * `Videojuego.kt` — `data class Videojuego(val id: Int, val titulo: String, val genero: String, val anio: Int, val nota: Double)`.
        * `Lista.kt` — `data class Lista(val id: Int, val nombre: String)`.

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
        * `ListaDAO.kt` → gestión de listas y relación con videojuegos:
            * `fun insertarLista(nombre: String): Int`
            * `fun eliminarLista(id: Int)`
            * `fun anyadirALista(idLista: Int, idVideojuego: Int)` → debe usar **transacción explícita**.
            * `fun obtenerVideojuegosDeUnaLista(idLista: Int): List<Videojuego>` → JOIN entre `ListasVideojuegos` y `Videojuegos`.

    ### Aplicación Principal (`Main.kt`)

    El `main` presenta un menú dividido en dos bloques que demuestra que toda la funcionalidad está operativa:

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

    --- LISTAS ---
    8. Crear lista
    9. Eliminar lista
    10. Añadir videojuego a una lista
    11. Ver videojuegos de una lista

    0. Salir
    ==========================================

    Escoge una opción:
    ```

    !!! info "Notas sobre el bloque LISTAS"
        - **Añadir un videojuego a una lista** (opción 10) debe usar `anyadirALista(idLista, idVideojuego)`, que internamente envuelve la inserción en `transaction { }`.
        - Al **eliminar una lista** (opción 9), elimina primero sus entradas en `listas_videojuegos` para respetar la integridad referencial (o configura la FK con `ON DELETE CASCADE`).
        - **Ver videojuegos de una lista** (opción 11) debe realizar el JOIN con `obtenerVideojuegosDeUnaLista(idLista)`.

    ### Documentación: El Fichero LEEME.md

    Tu proyecto debe incluir un fichero `LEEME.md` con al menos estas secciones:

    * **Nombre del proyecto y breve descripción**.
    * **Esquemas de Base de Datos**: nombres de tablas, columnas y relaciones (FK).
    * **Instrucciones de Ejecución**: requisitos (JDK, MySQL), cómo configurar la conexión en `ConexionBD.kt` y cómo ejecutar.
    * **Decisiones de Diseño** (Opcional): ¿Has usado `autoIncrement()` o `integer("id").autoIncrement()`? ¿Cómo gestionas la integridad referencial al eliminar?

    ### Criterios de Evaluación

    | Criterio | Puntos |
    |---|---|
    | Esquemas Exposed correctos (`Videojuegos`, `Listas`, `ListasVideojuegos`) | 2 |
    | CRUD completo de `VideojuegoDAO` | 2 |
    | Consultas avanzadas en `VideojuegoDAO` (filtros, top 3, año) | 2 |
    | `ListaDAO` con JOIN y transacción en `anyadirALista` | 2 |
    | Menú funcional en `Main.kt` | 1 |
    | `LEEME.md` completo | 1 |
    | **Total** | **10** |
