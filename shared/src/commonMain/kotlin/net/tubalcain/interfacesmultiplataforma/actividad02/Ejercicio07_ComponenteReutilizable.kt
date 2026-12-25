package net.tubalcain.interfacesmultiplataforma.actividad02

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Elemento(
    val titulo: String,
    val descripcion: String,
    val disponible: Boolean
)
@Composable

fun TarjetaElemento(
    elemento: Elemento,
    modifier: Modifier = Modifier
){
    Card(
        modifier = modifier.fillMaxWidth()
    ){
      Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp)
      )  {
          Text(
              text = elemento.titulo,
              fontSize = 18.sp,
              fontWeight = FontWeight.Bold
          )
          Text(
              text = elemento.descripcion,
              fontSize = 14.sp
          )
          Text(
              text = if (elemento.disponible){
                  "Disponible"
              } else "No disponible",
              color = if (elemento.disponible) {
                  Color(0xFF3c751b)
              } else Color(0xFFad2323),
                fontWeight = FontWeight.Bold
          )
         }
    }
}
@Composable
fun Ejercicio07_ComponenteReutilizable(
    modifier: Modifier = Modifier
){
    val elemento1 = Elemento(
        titulo = "Elemento 1",
        descripcion = "Descripción del elemento 1",
        disponible = true

    )
    val elemento2 = Elemento(
        titulo = "Elemento 2",
        descripcion = "Descripción del elemento 2",
        disponible = false
    )
    val elemento3 = Elemento(
        titulo = "Elemento 3",
        descripcion = "Descripción del elemento 3",
        disponible = true
    )
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        TarjetaElemento(elemento = elemento1)
        TarjetaElemento(elemento = elemento2)
        TarjetaElemento(elemento = elemento3)
    }
}
