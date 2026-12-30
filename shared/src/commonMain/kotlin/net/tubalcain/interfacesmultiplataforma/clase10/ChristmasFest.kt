package net.tubalcain.interfacesmultiplataforma.actividad04

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Actividad 04. Conserva una captura del estado inicial antes de editar.
private const val PRECIO = 12
private data class Reserva(val nombre: String, val entradas: Int)

@Composable
fun ChristmasFest() {
    var nombre by remember { mutableStateOf("") }
    val nombreLimpio = nombre.trim()
    var cantidad by remember { mutableStateOf("1") }
    var reserva by remember { mutableStateOf<Reserva?>(null) }
    var estado by remember { mutableStateOf("") }
    var textoCancelar by remember { mutableStateOf(false) }
    val numero = cantidad.toIntOrNull() ?: 0

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
            Column(modifier = Modifier.fillMaxSize().systemBarsPadding().padding(24.dp)) {
                Text("Christmas Fest", color = Color.Black, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text("12 € por entrada", color = Color.Black, fontSize = 20.sp)
                TextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") })
                TextField(
                    value = cantidad,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    onValueChange = {
                        if (it.isEmpty() || it.toIntOrNull() in 1..6) {
                            cantidad = it
                        }
                    },
                    label = { Text("Cantidad") })
                Text(
                    text = if (numero in 1..6) "Total: ${numero * PRECIO} €" else "Total: -- €",
                    fontSize = 20.sp
                )
                Row {
                    Button(onClick = {
                        when {
                            nombreLimpio.length < 2 -> {
                                estado = "El nombre debe tener al menos 2 caracteres."
                            }
                            numero !in 1..6 -> {
                                estado = "Introduce un número entero entre 1 y 6."
                            }
                            else -> {
                                reserva = Reserva(nombreLimpio, numero)
                                estado = ""
                            }
                        }
                    }) { Text("Reservar", fontSize = 20.sp) }
                    Button(onClick = {
                        if (reserva != null) {
                            textoCancelar = true
                        } else {
                            nombre = ""
                            cantidad = "1"
                            estado = ""
                        }
                    }) { Text("Cancelar", fontSize = 20.sp) }
                }
                Text(estado, color = Color.Red)
                reserva?.let { r ->
                    Text(
                        text = "Reserva confirmada: ${r.entradas} entrada(s) para ${r.nombre} (${r.entradas * PRECIO} €).",
                        color = Color(0xFF1B5E20),
                        fontSize = 18.sp
                    )
                }
            }
            if (textoCancelar) {
                AlertDialog(
                    onDismissRequest = { textoCancelar = false },
                    title = { Text("¿Anular reserva?") },
                    text = { Text("Si anulas la reserva se borrarán los datos. ¿Quieres conservarla o anularla?") },
                    dismissButton = {
                        TextButton(onClick = { textoCancelar = false }) {
                            Text("Conservar")
                        }
                    },
                    confirmButton = {
                        Button(onClick = {
                            reserva = null
                            nombre = ""
                            cantidad = "1"
                            estado = ""
                            textoCancelar = false
                        }) {
                            Text("Anular")
                        }
                    }
                )
            }
        }
    }
}
