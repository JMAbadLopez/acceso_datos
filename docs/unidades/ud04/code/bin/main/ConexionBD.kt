import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction
import schemas.ListasVideojuegos
import schemas.Listas
import schemas.Usuarios
import schemas.Videojuegos

object ConexionBD {

    // Configuración de la conexión
    private const val HOST = "localhost"
    private const val PORT = 3306
    private const val DATABASE = "videojuegos_orm"   // Nombre de la BD
    private const val USER = "root"
    private const val PASSWORD = ""

    // URL JDBC para MySQL, usada por Exposed
    private val URL = "jdbc:mysql://$HOST:$PORT/$DATABASE?useSSL=false&serverTimezone=UTC"

    // LA INSTANCIA DE LA CONEXIÓN EXPOSED
    lateinit var db: Database
        private set

    /**
     * Intenta establecer la conexión con Exposed e inicializa el esquema de la BD.
     * (CE b: Configuración de la herramienta ORM)
     */
    fun connect() {
        // 1. Establece la conexión con la BD a través de Exposed
        db = Database.connect(
            url = URL,
            driver = "com.mysql.cj.jdbc.Driver",
            user = USER,
            password = PASSWORD
        )

        // Pasamos 'db' para indicar qué conexión usar
        transaction(db) {
            // Crea las tablas si no existen
            SchemaUtils.create(Videojuegos, Usuarios, Listas, ListasVideojuegos)
        }

        println("[ConexionBD] Conectado a: $DATABASE")
    }

    /**
     * Función de prueba para verificar la conexión, manteniendo la estructura de la Unidad 3.
     */
    fun testConnection() {
        try {
            connect()
            println("[ConexionBD] testConnection() OK")
        } catch (e: Exception) {
            println("[ConexionBD] testConnection() FAILED: ${e.message}")
        }
    }
}
