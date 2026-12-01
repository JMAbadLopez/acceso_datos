package dao

import ConexionBD
import models.Videojuego
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction
import schemas.Listas
import schemas.ListasVideojuegos
import schemas.Videojuegos

object ListaDAO {

    fun insertarLista(nombre: String, idUsuario: Int): Int {
        return transaction(ConexionBD.db) {
            Listas.insert {
                it[Listas.nombre]    = nombre
                it[Listas.idUsuario] = idUsuario
            }[Listas.id]
        }
    }

    fun eliminarLista(id: Int) {
        transaction(ConexionBD.db) {
            // Remove related entries in the junction table first
            ListasVideojuegos.deleteWhere { ListasVideojuegos.idLista eq id }
            Listas.deleteWhere { Listas.id eq id }
        }
    }

    /**
     * Adds a videojuego to a lista using an explicit transaction.
     * If the insertion fails, the entire transaction is rolled back.
     */
    fun anyadirALista(idLista: Int, idVideojuego: Int) {
        transaction(ConexionBD.db) {
            ListasVideojuegos.insert {
                it[ListasVideojuegos.idLista]      = idLista
                it[ListasVideojuegos.idVideojuego] = idVideojuego
            }
        }
        println("Videojuego $idVideojuego added to lista $idLista.")
    }

    /**
     * Returns all videojuegos belonging to a given lista via JOIN.
     */
    fun obtenerVideojuegosDeUnaLista(idLista: Int): List<Videojuego> {
        return transaction(ConexionBD.db) {
            (ListasVideojuegos innerJoin Videojuegos)
                .selectAll()
                .where { ListasVideojuegos.idLista eq idLista }
                .map { row ->
                    Videojuego(
                        id     = row[Videojuegos.id],
                        titulo = row[Videojuegos.titulo],
                        genero = row[Videojuegos.genero],
                        anio   = row[Videojuegos.anio],
                        nota   = row[Videojuegos.nota]
                    )
                }
        }
    }
}
