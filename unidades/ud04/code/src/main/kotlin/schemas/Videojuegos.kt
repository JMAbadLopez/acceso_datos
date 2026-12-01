package schemas

import org.jetbrains.exposed.sql.Table

object Videojuegos : Table("videojuegos") {
    val id     = integer("id").autoIncrement()
    val titulo = varchar("titulo", 100)
    val genero = varchar("genero", 50)
    val anio   = integer("anio")
    val nota   = double("nota")

    override val primaryKey = PrimaryKey(id)
}
