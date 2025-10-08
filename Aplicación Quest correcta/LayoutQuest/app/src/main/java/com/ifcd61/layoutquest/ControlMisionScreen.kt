package com.ifcd61.layoutquest
// Namespace del módulo.

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
// Imports de layout, Material3, estado Compose y semántica de accesibilidad.

/**
 * Misión Final — Accesibilidad
 * Objetivo: contentDescription, tamaños táctiles y checklist simple.
 */
@Composable
fun ControlMisionScreen() {
    // Estados para cada ítem del checklist.
    var c1 by remember { mutableStateOf(false) }
    var c2 by remember { mutableStateOf(false) }
    var c3 by remember { mutableStateOf(false) }
    var c4 by remember { mutableStateOf(false) }
    var c5 by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()     // Ocupa todo el alto disponible.
            .padding(16.dp)    // Margen interno general.
    ) {
        Text("Checklist de accesibilidad", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp)) // Separación del título.

        // Fila por requisito con su estado y callback de cambio.
        LqCheck("Imágenes con contentDescription", c1) { c1 = it }
        LqCheck("Contraste suficiente (usa on* correcto)", c2) { c2 = it }
        LqCheck("Tamaños táctiles ≥ 48dp", c3) { c3 = it }
        LqCheck("Navegación clara", c4) { c4 = it }
        LqCheck("Dynamic type razonable", c5) { c5 = it }
    }
}

@Composable
private fun LqCheck(label: String, checked: Boolean, onChecked: (Boolean) -> Unit) {
    // Semántica para lectores de pantalla. Describe la fila por su etiqueta.
    val semantics = Modifier.semantics { contentDescription = label }

    Row {
        // Checkbox con estado controlado y semántica accesible.
        Checkbox(
            checked = checked,
            onCheckedChange = onChecked,
            modifier = semantics
        )
        // Texto de la opción con pequeño padding para separación visual.
        Text(
            label,
            modifier = Modifier.padding(top = 12.dp, start = 8.dp)
        )
    }
}

