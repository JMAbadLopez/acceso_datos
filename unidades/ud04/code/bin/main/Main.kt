import dao.ListaDAO
import dao.UsuarioDAO
import dao.VideojuegoDAO

fun main() {
    ConexionBD.connect()

    // Seed data: insert 5 videojuegos if the table is empty
    if (VideojuegoDAO.obtenerTodosLosVideojuegos().isEmpty()) {
        VideojuegoDAO.insertarVideojuego("Zelda: Breath of the Wild", "Aventura",     2017, 9.3)
        VideojuegoDAO.insertarVideojuego("Red Dead Redemption 2",     "Aventura",     2018, 9.5)
        VideojuegoDAO.insertarVideojuego("Hades",                     "Roguelike",    2020, 9.0)
        VideojuegoDAO.insertarVideojuego("Hollow Knight",             "Metroidvania", 2017, 8.8)
        VideojuegoDAO.insertarVideojuego("Celeste",                   "Plataformas",  2018, 9.0)
        println("Datos iniciales insertados.\n")
    }

    var opcion: Int
    val scanner = java.util.Scanner(System.`in`)

    do {
        println("""
            ===== CATÁLOGO DE VIDEOJUEGOS (ORM) =====

            --- VIDEOJUEGOS ---
            1. Ver todos los videojuegos
            2. Buscar videojuego por título
            3. Filtrar por género
            4. Top 3 por nota
            5. Añadir videojuego
            6. Actualizar nota
            7. Eliminar videojuego

            --- USUARIOS ---
            8. Crear usuario
            9. Eliminar usuario

            --- LISTAS ---
            10. Crear lista
            11. Eliminar lista
            12. Añadir videojuego a una lista
            13. Ver videojuegos de una lista

            0. Salir
            ==========================================
            Escoge una opción:
        """.trimIndent())

        opcion = scanner.nextInt()
        scanner.nextLine()

        when (opcion) {
            1 -> {
                println("\n--- TODOS LOS VIDEOJUEGOS ---")
                VideojuegoDAO.obtenerTodosLosVideojuegos().forEach { v ->
                    println("  [${v.id}] ${v.titulo} | ${v.genero} | ${v.anio} | ${v.nota}")
                }
            }
            2 -> {
                print("Fragmento del título: ")
                val fragmento = scanner.nextLine()
                val resultados = VideojuegoDAO.buscarPorTitulo(fragmento)
                if (resultados.isEmpty()) println("No encontrado.")
                else resultados.forEach { v ->
                    println("  [${v.id}] ${v.titulo} | ${v.genero} | ${v.anio} | ${v.nota}")
                }
            }
            3 -> {
                print("Género: ")
                val genero = scanner.nextLine()
                VideojuegoDAO.filtrarPorGenero(genero).forEach { v ->
                    println("  [${v.id}] ${v.titulo} | ${v.anio} | ${v.nota}")
                }
            }
            4 -> {
                println("\n--- TOP 3 POR NOTA ---")
                VideojuegoDAO.obtenerTop3PorNota().forEachIndexed { i, v ->
                    println("  ${i + 1}. ${v.titulo} — ${v.nota}")
                }
            }
            5 -> {
                print("Título: "); val titulo = scanner.nextLine()
                print("Género: "); val genero = scanner.nextLine()
                print("Año: ");    val anio   = scanner.nextInt()
                print("Nota: ");   val nota   = scanner.nextDouble(); scanner.nextLine()
                val id = VideojuegoDAO.insertarVideojuego(titulo, genero, anio, nota)
                println("Videojuego insertado con ID $id.")
            }
            6 -> {
                print("ID del videojuego: "); val id   = scanner.nextInt()
                print("Nueva nota: ");        val nota = scanner.nextDouble(); scanner.nextLine()
                VideojuegoDAO.actualizarNota(id, nota)
                println("Nota actualizada.")
            }
            7 -> {
                print("ID del videojuego a eliminar: "); val id = scanner.nextInt(); scanner.nextLine()
                VideojuegoDAO.eliminarVideojuego(id)
                println("Videojuego eliminado.")
            }
            8 -> {
                print("Nombre del usuario: "); val nombre = scanner.nextLine()
                print("Email: ");              val email  = scanner.nextLine()
                val id = UsuarioDAO.insertarUsuario(nombre, email)
                println("Usuario creado con ID $id.")
            }
            9 -> {
                print("ID del usuario a eliminar: "); val id = scanner.nextInt(); scanner.nextLine()
                UsuarioDAO.eliminarUsuario(id)
                println("Usuario eliminado.")
            }
            10 -> {
                print("Nombre de la lista: ");       val nombre    = scanner.nextLine()
                print("ID del usuario propietario: "); val idUsuario = scanner.nextInt(); scanner.nextLine()
                val id = ListaDAO.insertarLista(nombre, idUsuario)
                println("Lista creada con ID $id.")
            }
            11 -> {
                print("ID de la lista a eliminar: "); val id = scanner.nextInt(); scanner.nextLine()
                ListaDAO.eliminarLista(id)
                println("Lista eliminada.")
            }
            12 -> {
                print("ID de la lista: ");       val idLista      = scanner.nextInt()
                print("ID del videojuego: ");    val idVideojuego = scanner.nextInt(); scanner.nextLine()
                ListaDAO.anyadirALista(idLista, idVideojuego)
            }
            13 -> {
                print("ID de la lista: "); val idLista = scanner.nextInt(); scanner.nextLine()
                val videojuegos = ListaDAO.obtenerVideojuegosDeUnaLista(idLista)
                if (videojuegos.isEmpty()) println("La lista está vacía.")
                else videojuegos.forEach { v ->
                    println("  [${v.id}] ${v.titulo} | ${v.genero} | ${v.anio} | ${v.nota}")
                }
            }
            0 -> println("Saliendo...")
            else -> println("Opción no válida.")
        }
        println()

    } while (opcion != 0)

    scanner.close()
}
