package net.tubalcain.interfacesmultiplataforma.actividad02

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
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
            .fillMaxWidth()
    ){
        Text(
            text = "cabecera"
        )
        Text(
            text = "contenido"
        )
        Text(
            text = "pie"
        )
    }
}