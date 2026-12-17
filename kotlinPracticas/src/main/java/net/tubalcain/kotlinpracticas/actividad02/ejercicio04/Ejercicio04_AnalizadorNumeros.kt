package net.tubalcain.kotlinpracticas.actividad02.ejercicio04

fun main(){
val listaNums = listOf(4, 5, 8, -2, -3, -7, 0)
var sumarNum: Int
sumarNum = 0


    for (num in listaNums){
        sumarNum = sumarNum + num
    }
    println(sumarNum)

    val positivos: (Int) -> Boolean = {num -> num > 0}
    val pares: (Int) -> Boolean = {num -> num % 2 == 0}

    println(positivos)
    println(pares)

}
fun recibir(listaNums: List<Int>, accion: (Int) -> Boolean): Int{
    var cumplenCondicion = 0
    for (num in listaNums){
        //La lambda es como una funcion y llamo al numero, si lo cumple suma
        if(accion(num)){
            cumplenCondicion++
        }
    }
    return cumplenCondicion
}