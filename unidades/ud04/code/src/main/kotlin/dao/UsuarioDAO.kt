package dao

import ConexionBD
import models.Usuario
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.transactions.transaction
import schemas.Listas
import schemas.Usuarios

object UsuarioDAO {

    fun insertarUsuario(nombre: String, email: String): Int {
        return transaction(ConexionBD.db) {
            Usuarios.insert {
                it[Usuarios.nombre] = nombre
                it[Usuarios.email]  = email
            }[Usuarios.id]
        }
    }

    fun eliminarUsuario(id: Int) {
        transaction(ConexionBD.db) {
            // Eliminamos primero las listas del usuario para respetar la integridad referencial
            Listas.deleteWhere { Listas.idUsuario eq id }
            Usuarios.deleteWhere { Usuarios.id eq id }
        }
    }
}
