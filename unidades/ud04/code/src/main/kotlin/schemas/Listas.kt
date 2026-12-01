package schemas

import org.jetbrains.exposed.sql.Table

object Listas : Table("listas") {
    val id         = integer("id").autoIncrement()
    val nombre     = varchar("nombre", 100)
    val idUsuario  = reference("id_usuario", Usuarios.id)

    override val primaryKey = PrimaryKey(id)
}
