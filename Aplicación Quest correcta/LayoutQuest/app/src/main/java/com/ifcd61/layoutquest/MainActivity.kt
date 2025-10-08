package com.ifcd61.layoutquest
// Paquete del proyecto. Organiza las clases bajo este namespace.

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
// Imports necesarios: actividad base, función setContent para Compose,
// tema Material 3 con esquema oscuro y APIs de estado Compose.

class MainActivity : ComponentActivity() {
    // Activity principal que aloja la UI Compose.
    override fun onCreate(savedInstanceState: Bundle?) {
        // Punto de entrada del ciclo de vida de la Activity.
        super.onCreate(savedInstanceState)
        setContent {
            // Reemplaza el contenido de la Activity por una composición Compose.
            MaterialTheme(colorScheme = darkColorScheme()) {
                // Aplica tema Material 3 con paleta oscura a todo el árbol de composición.
                LayoutQuestApp()
                // Llama al composable raíz de la app.
            }
        }
    }
}

@Composable
fun LayoutQuestApp() {
    // Composable raíz que controla la navegación simple por estado.
    var currentScreen by remember { mutableStateOf("menu") }
    // Estado observable que guarda la pantalla actual.
    // remember: persiste el estado mientras el composable esté en memoria.
    // mutableStateOf: al cambiar, recompondrá los lugares que leen currentScreen.

    when (currentScreen) {
        // Según el valor, renderiza una pantalla u otra.
        "menu" -> MenuScreen { currentScreen = it }
        // Muestra el menú y recibe un callback que cambia la pantalla a la opción elegida.

        "hangar" -> HangarScreen { currentScreen = "menu" }
        // Pantalla Hangar. El callback vuelve al menú al invocarse.

        "cabina" -> CabinaScreen { currentScreen = "menu" }
        // Pantalla Cabina. Vuelta al menú al pulsar atrás.

        "carga" -> CargaScreen { currentScreen = "menu" }
        // Pantalla Carga. Igual patrón de retorno.

        "acoplamiento" -> AcoplamientoScreen { currentScreen = "menu" }
        // Pantalla Acoplamiento. Retorna al menú con el callback.
    }
}
// Nota: MenuScreen, HangarScreen, CabinaScreen, CargaScreen y AcoplamientoScreen
// son otros composables definidos en tu proyecto. Cada uno expone un callback
// (por ejemplo onBack) que aquí se usa para actualizar currentScreen.



