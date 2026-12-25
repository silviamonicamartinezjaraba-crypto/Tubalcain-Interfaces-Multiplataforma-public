package net.tubalcain.interfacesmultiplataforma.actividad02

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BotonOpcion(
    activado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Button(
        onClick = onClick,
        modifier = modifier
    ){
        Text(
            text = if (activado) "Desactivar" else "Activar"
        )
    }
}
@Composable
fun Ejercicio08_PadreHijo(
    modifier: Modifier = Modifier
){
    var activado by remember {mutableStateOf(false)}
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ){
        Text(
            text = if (activado) "Opción activada" else "Opción desactivada",
            fontSize = 20.sp
        )
        BotonOpcion(
            activado = activado,
            onClick = {
                activado = !activado
            }
        )
    }
}