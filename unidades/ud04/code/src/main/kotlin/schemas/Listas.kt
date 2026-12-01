package schemas

import org.jetbrains.exposed.sql.Table

object Listas : Table("listas") {
    val id     = integer("id").autoIncrement()
    val nombre = varchar("nombre", 100)

    override val primaryKey = PrimaryKey(id)
}
