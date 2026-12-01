package dao

import ConexionBD
import models.Videojuego
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.SqlExpressionBuilder.greaterEq
import org.jetbrains.exposed.sql.SqlExpressionBuilder.like
import org.jetbrains.exposed.sql.transactions.transaction
import schemas.Videojuegos

object VideojuegoDAO {

    // CE d: Aplicamos mecanismos de persistencia a los objetos (INSERT)
    fun insertarVideojuego(titulo: String, genero: String, anio: Int, nota: Double): Int {
        return transaction(ConexionBD.db) {
            Videojuegos.insert {
                it[Videojuegos.titulo] = titulo
                it[Videojuegos.genero] = genero
                it[Videojuegos.anio]   = anio
                it[Videojuegos.nota]   = nota
            }[Videojuegos.id]
        }
    }

    fun obtenerTodosLosVideojuegos(): List<Videojuego> {
        return transaction(ConexionBD.db) {
            Videojuegos.selectAll().map { row ->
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

    // CE e: Modificamos el objeto persistente (UPDATE)
    fun actualizarNota(id: Int, nuevaNota: Double) {
        transaction(ConexionBD.db) {
            Videojuegos.update({ Videojuegos.id eq id }) {
                it[nota] = nuevaNota
            }
        }
    }

    fun eliminarVideojuego(id: Int) {
        transaction(ConexionBD.db) {
            Videojuegos.deleteWhere { Videojuegos.id eq id }
        }
    }

    // CE f: Consulta con ordenación — consultas avanzadas

    fun filtrarPorGenero(genero: String): List<Videojuego> {
        return transaction(ConexionBD.db) {
            Videojuegos.selectAll()
                .where { Videojuegos.genero eq genero }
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

    fun buscarPorTitulo(fragmento: String): List<Videojuego> {
        return transaction(ConexionBD.db) {
            Videojuegos.selectAll()
                .where { Videojuegos.titulo like "%$fragmento%" }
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

    fun obtenerTop3PorNota(): List<Videojuego> {
        return transaction(ConexionBD.db) {
            Videojuegos.selectAll()
                .orderBy(Videojuegos.nota, SortOrder.DESC)
                .limit(3)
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

    fun obtenerVideojuegosDesdeAnio(anio: Int): List<Videojuego> {
        return transaction(ConexionBD.db) {
            Videojuegos.selectAll()
                .where { Videojuegos.anio greaterEq anio }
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
