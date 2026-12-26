package net.tubalcain.kotlinpracticas.actividad02.ejercicio01

data class Usuario (
    val nombre: String,
    val edad: Int,
    val altura: Double,
    val estudiaProgramacion: Boolean
)

fun main(){

    val nombre: String = "Anacleta"
    val edad: Int = 22
    val altura: Double = 1.73
    val estudiaProgramacion: Boolean = true

    var puntos: Int = 0
    puntos = puntos + 10
    puntos = puntos + 5

    println("Nombre: $nombre, Edad: $edad, Altura: $altura, Estudia programación: $estudiaProgramacion")
    println("Puntos: $puntos")
    val usuario1 = Usuario(nombre, edad, altura, estudiaProgramacion)
    val usuarioCopia = usuario1.copy(edad = 20)

    println("Usuario 1: " + usuario1)
    println("Usuario 2: " + usuarioCopia)

    println(usuario1 == usuarioCopia)
    /**
     * val: si ya le asignaste algo no puedes cambiarlo
     * var: si que puede cambiar
     * El objeto original no cambia porque no le he dado nada para cambiar la edad
     * y el otro usuario cuando lo creo le digo que me copie todo el usuario pero le digo
     * que la edad es 20.
     */
}