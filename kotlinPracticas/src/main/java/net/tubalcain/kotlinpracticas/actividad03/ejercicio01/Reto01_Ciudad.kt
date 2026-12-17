package net.tubalcain.kotlinpracticas.actividad03.ejercicio01

fun main() {
    // Desarrolla aquí las pruebas del ejercicio.
    //No es ciudad pero bueno
    val ciudadMayusculas = mayusculasCiudad("Tarazona")
    println(ciudadMayusculas)

    //Aqui le estamos diciendo que es null
    val ciudadNull = mayusculasCiudad(null)
    //en cuyo caso tiene que decir que si es null es Sin ciudad
    if (ciudadNull == null){
        println("Sin ciudad")
    }
}
//En esta función le pasamos el parámetro ciudad que es un String nulable (que puede ser null)
// Y que devuelve un String nulable, este caso lo convierte a mayúsculas
fun mayusculasCiudad(ciudad: String?):String?{
    return ciudad?.uppercase()
}
