package net.tubalcain.kotlinpracticas.actividad02.ejercicio02

fun main(){
    val a: Double
    var b: Double
    a = 7.5
    b = 4.25
    println("Suma: ${sumar(a, b)}")
    println("Resta: ${restar(a, b)}")
    println("Multiplicación: ${multiplicar(a, b)}")
    println("División: ${dividir(a, b)}")
    b = 0.0
    val division = dividir(a, b)
    if (division == null) {
        //println("División: $division")
        println("No puedes dividir entre 0")
    }
}
fun sumar(a: Double, b: Double): Double{
    return a + b
}
fun restar(a: Double, b: Double): Double{
    return a - b
}
fun multiplicar(a: Double, b: Double): Double{
    return a * b
}
fun dividir(a: Double, b: Double): Double?{
    if (b == 0.0) {
        return null
    } else {
        return a / b
    }
}