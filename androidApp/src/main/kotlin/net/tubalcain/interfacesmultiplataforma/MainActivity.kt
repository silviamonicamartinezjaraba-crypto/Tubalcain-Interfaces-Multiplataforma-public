package net.tubalcain.interfacesmultiplataforma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import net.tubalcain.interfacesmultiplataforma.actividad02.Ejercicio05_EstructuraPantalla
import net.tubalcain.interfacesmultiplataforma.actividad02.Ejercicio06_Contador
import net.tubalcain.interfacesmultiplataforma.actividad02.Ejercicio07_ComponenteReutilizable
import net.tubalcain.interfacesmultiplataforma.actividad02.Ejercicio08_PadreHijo
import net.tubalcain.interfacesmultiplataforma.planazoApp.screens.PlanazoApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            Ejercicio08_PadreHijo()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
//    RegisterScreen()
}

