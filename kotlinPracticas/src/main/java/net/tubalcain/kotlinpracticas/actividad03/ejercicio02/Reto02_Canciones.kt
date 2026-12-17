package net.tubalcain.kotlinpracticas.actividad03.ejercicio02

data class Cancion(
    val titulo: String,
    val segundos: Int,
    val favorita: Boolean
)

fun main() {
    val canciones = listOf(
        Cancion("Aurora", 180, true),
        Cancion("Bruma", 240, false),
        Cancion("Norte", 120, true),
        Cancion("Eco", 210, false)
    )

    // Desarrolla aquí el ejercicio.
    //Canciones obtenidas de + de 200 segundos
    val canciones200Segs = canciones.filter { it.segundos > 200 }
    //escribimos los títulos de las canciones obtenidas
    println(canciones200Segs.map { it.titulo })
    //Buscamos la canción Sol
    val buscarCancion = canciones.find {
        it.titulo == "Sol"
    }
    //Como puede ser nulable, en el caso de que sea nulo pone No encontrada,
    // si cambio Sol por Aurora sale Aurora
    println(buscarCancion?.titulo ?: "No encontrada")
}