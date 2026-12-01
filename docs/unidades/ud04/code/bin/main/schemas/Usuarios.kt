package schemas

import org.jetbrains.exposed.sql.Table

object Usuarios : Table("usuarios") {
    val id     = integer("id").autoIncrement()
    val nombre = varchar("nombre", 100)
    val email  = varchar("email", 150)

    override val primaryKey = PrimaryKey(id)
}
