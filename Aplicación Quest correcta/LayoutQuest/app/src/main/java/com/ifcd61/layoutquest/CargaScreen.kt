package com.ifcd61.layoutquest
// Namespace del módulo.

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// Imports de layouts, grid perezosa, Material3, formas y preview.

@Composable
fun CargaScreen(onBack: () -> Unit) {
    // Contenedor que expone maxWidth/maxHeight para diseño responsive.
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()                 // Ocupa toda la pantalla.
            .background(Color(0xFF1A1A2E)) // Fondo oscuro base.
    ) {
        // Regla responsive: 2 columnas si ancho < 600dp, si no 3.
        val columns = if (maxWidth >= 600.dp) 3 else 2

        Column(modifier = Modifier.fillMaxSize()) {
            // Cabecera con botón volver e indicador de columnas activas.
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Botón accesible: garantiza ~48x48dp mínimo y padding interno.
                TextButton(
                    onClick = onBack,
                    modifier = Modifier.minimumInteractiveComponentSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Text("<= Volver", color = Color(0xFF4A90E2), fontSize = 24.sp)
                }

                // Chip informativo con el número de columnas actuales.
                Surface(
                    color = Color(0xFF16213E),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        "Columnas: $columns",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        color = Color(0xFF27AE60),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Grid vertical perezosa con celdas fijas = columns calculadas.
            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                modifier = Modifier
                    .weight(1f)
                    .testTag("cargo_grid"),                 // Tag para tests UI.
                contentPadding = PaddingValues(16.dp),       // Padding del grid.
                horizontalArrangement = Arrangement.spacedBy(12.dp), // Separación X.
                verticalArrangement = Arrangement.spacedBy(12.dp)     // Separación Y.
            ) {
                // 12 ítems de muestra.
                items(12) { index ->
                    CargoItem(index)
                }
            }
        }
    }
}

@Composable
fun CargoItem(index: Int) {
    // Tarjeta cuadrada para cada paquete de carga.
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f), // Mantiene proporción 1:1 (cuadrado).
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF16213E))
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center // Centra el contenido.
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("📦", fontSize = 40.sp) // Icono de carga.
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "Carga ${index + 1}",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "${(index + 1) * 120} kg", // Peso de ejemplo por ítem.
                    color = Color.Gray,
                    fontSize = 11.sp
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, widthDp = 400)
@Composable
fun CargaScreenPreview2Col() {
    // Preview simulando teléfono ~400dp de ancho → 2 columnas.
    MaterialTheme(colorScheme = darkColorScheme()) {
        CargaScreen(onBack = {})
    }
}

@Preview(showBackground = true, showSystemUi = true, widthDp = 700)
@Composable
fun CargaScreenPreview3Col() {
    // Preview simulando tablet ~700dp de ancho → 3 columnas.
    MaterialTheme(colorScheme = darkColorScheme()) {
        CargaScreen(onBack = {})
    }
}
