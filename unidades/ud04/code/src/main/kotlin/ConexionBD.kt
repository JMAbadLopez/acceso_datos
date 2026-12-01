import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction
import schemas.ListasVideojuegos
import schemas.Listas
import schemas.Usuarios
import schemas.Videojuegos

object ConexionBD {

    // Connection settings
    private const val HOST = "localhost"
    private const val PORT = 3306
    private const val DATABASE = "videojuegos_orm"   // Database name
    private const val USER = "root"
    private const val PASSWORD = ""

    // JDBC URL for MySQL, used by Exposed
    private val URL = "jdbc:mysql://$HOST:$PORT/$DATABASE?useSSL=false&serverTimezone=UTC"

    // EXPOSED DATABASE INSTANCE
    lateinit var db: Database
        private set

    /**
     * Attempts to establish the connection with Exposed and initializes the DB schema.
     * (CE b: ORM tool configuration)
     */
    fun connect() {
        // 1. Establish the database connection via Exposed
        db = Database.connect(
            url = URL,
            driver = "com.mysql.cj.jdbc.Driver",
            user = USER,
            password = PASSWORD
        )

        // Pass 'db' to specify which connection to use
        transaction(db) {
            // Creates the tables if they do not exist yet
            SchemaUtils.create(Videojuegos, Usuarios, Listas, ListasVideojuegos)
        }

        println("[ConexionBD] Connected to: $DATABASE")
    }

    /**
     * Test function to verify the connection, keeping the structure from Unit 3.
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
