package net.tubalcain.interfacesmultiplataforma.actividad02

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text

@Composable
fun Ejercicio05_EstructuraPantalla(
    modifier: Modifier = Modifier
) {
    //Padre
    Column(
        modifier = modifier
            .fillMaxSize()
    ){
        Cabecera()
        Contenido(modifier = Modifier.weight(1f))
        Pie()
    }
}
@Composable
fun Cabecera(
    modifier: Modifier = Modifier
){
    Box(
        modifier = modifier.fillMaxSize()
    ){
        Text(
            text = "cabecera"
        )
    }
}
@Composable
fun Contenido(
    modifier: Modifier = Modifier
){
    Row(){
        Text(
            text = "elemento1"
        )
        Text(
            text = "elemento2"
        )
    }
    Text(
        text = "contenido"
    )
}
@Composable
fun Pie(
    modifier: Modifier = Modifier
){
    Text(
        text = "pie"
    )
}