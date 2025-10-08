package com.ifcd61.layoutquest
// Namespace del módulo.

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// Imports de layouts, Material3, formas, tipografía, preview y testing.

@Composable
fun CabinaScreen(onBack: () -> Unit) {
    // Pantalla Cabina. Recibe callback para volver.
    Column(
        modifier = Modifier
            .fillMaxSize()                 // Ocupa toda la altura.
            .background(Color(0xFF1A1A2E)) // Fondo base oscuro.
            .padding(24.dp)                // Margen interno general.
    ) {
        // Botón de retorno simple en la parte superior.
        TextButton(onClick = onBack) {
            Text(
                "<= Volver",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(0.dp, 20.dp),
                color = Color(0xFF4A90E2),
                fontSize = 24.sp
            )
        }

        Spacer(modifier = Modifier.height(40.dp)) // Espacio antes de la tarjeta.

        // Tarjeta con la ficha del piloto.
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("pilot_card"), // Tag para pruebas UI.
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF16213E))
        ) {
            Column {
                // Cabecera de la tarjeta: avatar + datos del piloto.
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF2D3561)) // Banda superior.
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Avatar circular con clip y color de fondo.
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF9B59B6))
                            .testTag("pilot_avatar"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("👨‍🚀", fontSize = 32.sp)
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    // Nombre y rol. weight(1f) ocupa el espacio restante.
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Capitán Elena Navarro",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            "Piloto Clase A",
                            fontSize = 14.sp,
                            color = Color(0xFFBB86FC)
                        )
                    }
                }

                // Descripción breve con límite de líneas y elipsis.
                Text(
                    "Veterana de 15 misiones espaciales con especialización en maniobras " +
                            "de alta precisión. Certificada en navegación interestelar y operaciones " +
                            "de emergencia. Récord de 2,400 horas de vuelo sin incidentes. " +
                            "Condecorada con la medalla de honor espacial.",
                    modifier = Modifier
                        .padding(16.dp)
                        .testTag("pilot_description"),
                    fontSize = 14.sp,
                    color = Color.LightGray,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )

                // Botón de acción “Armar”.
                Button(
                    onClick = { /* TODO: implementar acción de armado */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .height(48.dp)
                        .testTag("arm_button"),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF9B59B6))
                ) {
                    Text("Armar", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CabinaScreenPreview() {
    // Preview con sistema visible y tema oscuro.
    MaterialTheme(colorScheme = darkColorScheme()) {
        CabinaScreen(onBack = {}) // Callback vacío para preview.
    }
}
