package com.ifcd61.layoutquest
// Namespace del módulo.

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// Imports de layouts, Material3, colores, tags de test y preview.

@Composable
fun HangarScreen(onBack: () -> Unit) {
    // Pantalla Hangar. Recibe callback para volver.
    Column(
        modifier = Modifier
            .fillMaxSize()                 // Ocupa alto completo.
            .background(Color(0xFF1A1A2E)) // Fondo base oscuro.
            .padding(16.dp)               // Margen interno general.
    ) {
        // Encabezado: logo a la izquierda, contador a la derecha.
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("hangar_header"), // Tag para pruebas UI.
            horizontalArrangement = Arrangement.SpaceBetween, // Separa extremos.
            verticalAlignment = Alignment.CenterVertically    // Centra verticalmente.
        ) {
            Text(
                "🚀 SpaceRoutes",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            // Chip con contador/tiempo.
            Surface(
                color = Color(0xFF2D3561),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    "05:47",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4A90E2)
                )
            }
        }

        // Área central de estado. weight(1f) ocupa el resto disponible.
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f) // Empuja el footer abajo.
                .padding(vertical = 16.dp)
                .background(Color(0xFF16213E), RoundedCornerShape(16.dp))
                .testTag("hangar_status"),
            contentAlignment = Alignment.Center // Centra su contenido.
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("⚡", fontSize = 64.sp) // Icono grande.
                Spacer(modifier = Modifier.height(16.dp)) // Separación.
                Text(
                    "Preparando nave...",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    "Sistemas inicializando",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
        }

        // Zona inferior: botones de acción.
        Column(modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = { /* TODO: iniciar secuencia */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .testTag("start_button"),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF27AE60))
            ) {
                Text("Iniciar Secuencia", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(12.dp)) // Respiro entre botones.

            Button(
                onClick = onBack, // Vuelve usando el callback.
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5A5A5A))
            ) {
                Text("Volver", fontSize = 16.sp)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HangarScreenPreview() {
    // Preview con sistema visible y tema oscuro.
    MaterialTheme(colorScheme = darkColorScheme()) {
        HangarScreen(onBack = {}) // Callback vacío para preview.
    }
}
