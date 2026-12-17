package net.tubalcain.kotlinpracticas.actividad02.ejercicio03


fun main(){
    val nota: Double
    val notaValida: String
    nota = 7.0
    println(recibeNota(nota))
    println(esNotaValida(nota))
}
fun recibeNota(nota: Double): String{
    return when{
        nota < 5.0 -> "Suspenso"
        nota < 7.0 -> "Aprobado"
        nota < 9.0 -> "Notable"
        nota < 0.0 && nota > 10.0 -> "Nota no válida"
        else -> "Sobresaliente"
    }
}
fun esNotaValida(nota: Double): Boolean{
    if (nota >= 5 && nota <= 10){
        return true
    } else {
        return false
    }
}