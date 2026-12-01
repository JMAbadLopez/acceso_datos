package schemas

import org.jetbrains.exposed.sql.Table

object ListasVideojuegos : Table("listas_videojuegos") {
    val idLista      = reference("id_lista", Listas.id)
    val idVideojuego = reference("id_videojuego", Videojuegos.id)

    override val primaryKey = PrimaryKey(idLista, idVideojuego)
}
