package net.tubalcain.interfacesmultiplataforma.actividad02

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Ejercicio05_EstructuraPantalla(
    modifier: Modifier = Modifier
) {
    //Padre
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFff9933))
            .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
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
        modifier = modifier.fillMaxWidth()
                            .background(Color(0xFF95591e)),
        contentAlignment = Alignment.Center
    ){
        Text(
            text = "cabecera",
            color = Color.Black,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
@Composable
fun Contenido(
    modifier: Modifier = Modifier
){
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ){
        Column(
            modifier = Modifier
                .background(Color(0xFFffbf80))
                .padding(16.dp)
        ){
            Text(
                text = "elemento1",
                color = Color.Black,
                fontSize = 16.sp,
            )
        }
        Column(
            modifier = Modifier
                .background(Color(0xFFffbf80))
                .padding(16.dp)
        ){
            Text(
                text = "elemento2",
                color = Color.Black,
                fontSize = 16.sp
                )
        }
    }
}
@Composable
fun Pie(
    modifier: Modifier = Modifier
){
    Box(
        modifier = modifier.fillMaxWidth()
            .background(Color(0xFF95591e))
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ){
        Text(
            text = "pie",
            color = Color.White
        )
    }

}