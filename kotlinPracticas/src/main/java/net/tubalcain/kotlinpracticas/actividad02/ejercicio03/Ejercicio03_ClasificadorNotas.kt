package net.tubalcain.kotlinpracticas.actividad02.ejercicio03


fun main(){
    val nota: Double
    println("4.9: " + recibeNota(4.9))
    println(esNotaValida(4.9))
    println("5.0: " + recibeNota(5.0))
    println(esNotaValida(5.0))
    println("7.0: " + recibeNota(7.0))
    println(esNotaValida(7.0))
    println("9.0: " + recibeNota(9.0))
    println(esNotaValida(9.0))
    println("10.0: " + recibeNota(10.0))
    println(esNotaValida(10.0))
    println("11.0: " + recibeNota(11.0))
    println(esNotaValida(11.0))
}
fun recibeNota(nota: Double): String{
    return when{
        nota < 5.0 -> "Suspenso"
        nota < 7.0 -> "Aprobado"
        nota < 9.0 -> "Notable"
        nota < 0.0 || nota > 10.0 -> "Nota no válida"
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