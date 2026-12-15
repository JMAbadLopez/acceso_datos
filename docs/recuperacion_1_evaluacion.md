---
hide:
  - navigation
  - toc
---

<style>
  /* Solo afecta a esta página: el contenido ocupa todo el ancho */
  .md-grid { max-width: none; }
  .md-sidebar--primary, .md-sidebar--secondary { display: none; }
  .md-content { margin: 0 auto; max-width: 70rem; }
</style>

# Recuperación 1ª Evaluación: Recetario de Cocina

!!! danger "📁 Entrega"
    Este documento es la **recuperación de las actividades prácticas de la 1ª evaluación**. Cada sección corresponde a un Resultado de Aprendizaje (RA) y debe entregarse como un **proyecto Kotlin independiente**. Solo debes realizar la sección del RA que tengas pendiente de recuperar. El proyecto debe ejecutarse sin errores para poder ser calificado.

En lugar del catálogo de videojuegos, trabajarás con un **recetario de cocina**. La entidad principal es la `Receta`, que se almacena primero en ficheros (RA1) y después en una base de datos relacional (RA2).

---

## 📂 Sección 1: Gestión de ficheros (RA1)

!!! info "RA1"
    Desarrolla aplicaciones que gestionan información almacenada en ficheros, identificando el campo de aplicación de los mismos y utilizando clases específicas.

### 🎯 Práctica 1: Proyecto y datos iniciales

!!! warning "🎯 Práctica 1: Proyecto y datos iniciales"
    Crea un proyecto Kotlin con Gradle llamado `recetario-ficheros`. Dentro, crea la carpeta `datos_ini` y el fichero `datos_ini/recetas.csv` con este contenido:

    ```text
    1;Tortilla de patatas;Plato principal;45;9.4
    2;Gazpacho;Entrante;20;8.8
    3;Paella valenciana;Plato principal;90;9.6
    4;Crema catalana;Postre;40;9.0
    5;Ensalada César;Entrante;15;8.2
    ```

    **`data class` obligatoria:**

    ```kotlin
    data class Receta(
        val id: Int,
        val nombre: String,
        val categoria: String,
        val tiempoMin: Int,
        val valoracion: Double
    )
    ```

### 🎯 Práctica 2: CRUD con CSV

!!! warning "🎯 Práctica 2: CRUD con CSV"
    Construye un gestor del recetario que persista los datos en `recetas.csv`. El programa mostrará este menú en bucle hasta que el usuario elija `0`:

    ```text
    ===== RECETARIO DE COCINA =====
    1. Gestión CSV
    0. Salir
    ===============================
    ```

    El submenú **Gestión CSV** tendrá estas opciones:

    ```text
    --- Gestión CSV ---
    1. Listar todas las recetas
    2. Buscar receta por ID
    3. Añadir nueva receta
    4. Modificar valoración de una receta
    5. Eliminar receta
    0. Volver al menú principal
    ```

    **Requisitos:**

    * Implementa una función para cada opción del submenú.
    * Al **añadir**, el ID nuevo se genera automáticamente (`max(ids) + 1`).
    * Al **eliminar**, se pide confirmación antes de borrar.
    * La lista se guarda en el CSV tras cada operación de escritura.
    * Valida la entrada: ID inexistente, valoración fuera del rango `[0.0, 10.0]`, tiempo no numérico u opción no válida.
    * Usa `readlnOrNull()`, `toIntOrNull()` y `toDoubleOrNull()` en todas las lecturas de consola.

### 🎯 Práctica 3: Lectura desde XML y JSON

!!! warning "🎯 Práctica 3: Lectura desde XML y JSON"
    Amplía el menú principal con dos opciones nuevas:

    ```text
    ===== RECETARIO DE COCINA =====
    1. Gestión CSV
    2. Leer recetario desde XML
    3. Leer recetario desde JSON
    0. Salir
    ===============================
    ```

    * Crea tú mismo los ficheros `recetas.xml` y `recetas.json` con las 5 recetas de la Práctica 1.
    * Cada opción lee su fichero, **carga las recetas en memoria** y las muestra por consola.
    * Gestiona los errores: fichero inexistente o con formato incorrecto (informa con un mensaje, sin que el programa se cierre).

### 🎯 Práctica 4: Conversiones entre formatos

!!! warning "🎯 Práctica 4: Conversiones entre formatos"
    Añade la opción `4. Conversiones entre formatos`. El recetario en memoria debe poder **exportarse** a cualquiera de los tres formatos (CSV, XML y JSON), generando el fichero con el nombre `recetas_exportadas.<extensión>`. Comprueba que el fichero generado puede volver a leerse con las opciones anteriores.

### 🎯 Práctica 5: Fichero binario de acceso aleatorio

!!! warning "🎯 Práctica 5: Fichero binario de acceso aleatorio"
    Añade la opción `5. Gestión fichero BIN` con este submenú:

    ```text
    ===== CRUD fichero BIN =====
    1. Importar información de un fichero de intercambio
    2. Leer información del fichero binario
    3. Añadir un registro nuevo
    4. Modificar un registro existente (por ID)
    5. Eliminar un registro existente (por ID)
    0. Volver
    ```

    **Requisitos:**

    * Define el tamaño en bytes de cada campo para que el registro coincida con la `data class` `Receta` (`Int` = 4 bytes, `Double` = 8 bytes, `String` = longitud fija rellenada con espacios). Justifica tus longitudes en el `LEEME.md`.
    * **Importar:** vacía (o crea) el fichero binario y carga los datos desde un CSV, XML o JSON.
    * **Leer:** muestra por consola todos los registros del fichero.
    * **Añadir:** pide un ID válido (número y no existente) y el resto de campos validados, y añade el registro al final.
    * **Modificar:** pide un ID válido, localiza el registro (si no existe, informa y no cambia nada), muestra el nombre de la receta, pide el nuevo valor y actualiza el fichero.
    * **Eliminar:** pide un ID válido, localiza el registro, muestra el nombre, pide confirmación y lo elimina (informando en ambos casos).

### Documentación: el fichero `LEEME.md`

Tu proyecto debe incluir un fichero `LEEME.md` con al menos estas secciones:

* **Nombre del proyecto y breve descripción**.
* **Estructura de datos**: la `data class` y el diseño del registro binario (campo, tipo y bytes, con el tamaño total).
* **Instrucciones de ejecución**: requisitos (JDK), ficheros de datos necesarios y cómo ejecutar.
* **Decisiones de diseño** (opcional pero recomendado): por qué elegiste esas longitudes y ese formato de importación.

---

## 🗄️ Sección 2: Bases de datos relacionales (RA2)

!!! info "RA2"
    Desarrolla aplicaciones que gestionan información almacenada en bases de datos relacionales, manteniendo la integridad y consistencia de los datos.

En esta sección el recetario pasa a almacenarse en una **base de datos relacional**. Crea un proyecto Kotlin con Gradle llamado `recetario-bd`.

!!! warning "Requisito imprescindible"
    La entrega contendrá únicamente los archivos de **tu proyecto**: `ConexionBD.kt`, tus `data classes`, tus DAOs y `Main.kt`. No debe quedar ningún rastro de los ejemplos del profesor.

### 🎯 Práctica 1: Base de datos y gestor de conexión

!!! warning "🎯 Práctica 1: Base de datos y gestor de conexión"
    1. Crea una base de datos **SQLite** con la tabla `recetas` (clave primaria autogenerada) que almacene los mismos campos que la `data class` `Receta`: `id`, `nombre`, `categoria`, `tiempo_min` y `valoracion`.
    2. Inserta las 5 recetas de la sección anterior.
    3. Implementa el objeto `ConexionBD` con las funciones `connect()` y `testConnection()`.

### 🎯 Práctica 2: Modelo y patrón DAO

!!! warning "🎯 Práctica 2: Modelo y patrón DAO"
    1. Crea la `data class` `Receta(val id: Int?, val nombre: String, val categoria: String, val tiempoMin: Int, val valoracion: Double)`, con `id` nulable (lo genera la BD).
    2. Implementa `RecetaDAO` con el **CRUD completo**: insertar, obtener todas, obtener por ID, actualizar y eliminar. Usa **consultas parametrizadas** (`PreparedStatement`).
    3. Orquesta la aplicación desde `Main.kt` con un menú que permita probar cada operación.

### 🎯 Práctica 3: Nuevas entidades y relaciones

!!! warning "🎯 Práctica 3: Nuevas entidades y relaciones"
    Amplía el modelo con **dos tablas nuevas** y una tabla intermedia, de forma que las recetas se agrupen en recetarios que pertenecen a un cocinero:

    * `cocineros` — diseña sus columnas.
    * `recetarios` — con `id`, `nombre` y una **clave foránea** hacia `cocineros`, de modo que cada recetario pertenezca a un cocinero.
    * `recetarios_recetas` — **tabla intermedia** entre `recetarios` y `recetas` (relación muchos a muchos).

    Todas las relaciones deben implementarse con **claves primarias (PK) y foráneas (FK)**. **El diseño del esquema SQL es parte de la entrega**: no se proporciona el código.

    Las tablas deben estar **pobladas** con al menos 5 recetas, 3 cocineros y 3 recetarios (cada uno asignado a un cocinero diferente). Entrega un fichero `datos/recetario.sql` con el esquema completo (`CREATE TABLE`) y la inserción de datos (`INSERT`).

### 🎯 Práctica 4: Transacciones

!!! warning "🎯 Práctica 4: Transacciones"
    Implementa la función `anyadirARecetario(idRecetario: Int, idReceta: Int)`, que añade una receta a un recetario y **debe ejecutarse dentro de una transacción**: si la operación falla, se revierte (`rollback`) y no se guarda ningún cambio. Sin transacción, la práctica se considera no superada.

### 🎯 Práctica 5: Migración a MySQL o PostgreSQL

!!! warning "🎯 Práctica 5: Migración a MySQL o PostgreSQL"
    Migra la base de datos de SQLite a **MySQL o PostgreSQL**. Adapta `ConexionBD` (driver, URL y credenciales) y el script `recetario.sql` si es necesario. La aplicación debe funcionar igual que antes.

### 🎯 Práctica 6: Aplicación final

!!! warning "🎯 Práctica 6: Aplicación final"
    **Estructura del código (Kotlin):**

    * `ConexionBD.kt`: configurado para MySQL o PostgreSQL.
    * Una `data class` por tabla: `Receta.kt`, `Cocinero.kt`, `Recetario.kt` y `RecetarioReceta.kt`.
    * DAOs:
        * `RecetaDAO.kt` → CRUD completo.
        * `CocineroDAO.kt` → solo `insertar` y `eliminar`.
        * `RecetarioDAO.kt` → solo `insertar` y `eliminar` (la inserción debe recibir el `idCocinero` al que pertenece el recetario).
        * `RecetarioRecetaDAO.kt` → `insertar` (con transacción) y `fun obtenerRecetasDeRecetario(idRecetario: Int): List<Receta>`.

    **Aplicación principal (`Main.kt`).** El `main` presenta un menú dividido en tres bloques:

    ```text
    ===== RECETARIO DE COCINA =====

    --- RECETAS ---
    1. Ver todas las recetas
    2. Buscar receta por ID
    3. Añadir receta
    4. Modificar receta
    5. Eliminar receta

    --- COCINEROS ---
    6. Crear cocinero
    7. Eliminar cocinero

    --- RECETARIOS ---
    8. Crear recetario
    9. Eliminar recetario
    10. Añadir receta a un recetario
    11. Ver recetas de un recetario

    0. Salir
    ===============================

    Escoge una opción:
    ```

    !!! info "Notas sobre el bloque RECETARIOS"
        - Al **crear un recetario** (opción 8), el programa debe pedir también el ID del cocinero al que pertenece. Si el cocinero no existe, no se creará el recetario.
        - **Añadir una receta a un recetario** (opción 10) debe usar la función con transacción de la Práctica 4.
        - Al **eliminar un cocinero** (opción 7), ten en cuenta la integridad referencial: si tiene recetarios asociados, deberás eliminarlos antes (o configurar la FK con `ON DELETE CASCADE`).
        - **Ver recetas de un recetario** (opción 11) debe realizar un `JOIN` entre las tablas implicadas.

### Documentación: el fichero `LEEME.md`

Tu proyecto debe incluir un fichero `LEEME.md` con al menos estas secciones:

* **Nombre del proyecto y breve descripción**.
* **Estructura de la base de datos**: diseño de las cuatro tablas y sus relaciones (puedes incluir el diagrama ER o el script SQL).
* **Instrucciones de ejecución**: requisitos, cómo crear la BD y cómo configurar la conexión.
* **Decisiones de diseño** (opcional pero recomendado): ¿qué campos tiene la tabla `cocineros`? ¿cómo has gestionado la relación con `recetarios`? ¿MySQL o PostgreSQL?
