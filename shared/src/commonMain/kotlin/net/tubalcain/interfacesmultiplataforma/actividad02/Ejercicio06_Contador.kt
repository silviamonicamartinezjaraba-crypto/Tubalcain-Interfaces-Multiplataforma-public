package net.tubalcain.interfacesmultiplataforma.actividad02

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.ktor.http.ContentType

@Composable
fun Ejercicio06_Contador(
    modifier: Modifier = Modifier
){
    var contador by remember { mutableStateOf(0) }
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            text = "Contador: $contador"
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ){
            Button(
                onClick = {
                    if (contador > 0) {
                        contador--
                    }
                }
            ){
                Text(
                    text = "-1"
                )
            }
            Button(
                onClick = {
                    contador = 0
                }
            ) {
                Text(
                    text = "Reiniciar"
                )
            }
            Button(
                onClick = {
                    contador++
                }
            ){
                Text(
                    text = "+1"
                )
            }
        }
    }
}