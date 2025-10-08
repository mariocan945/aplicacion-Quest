package com.ifcd61.layoutquest
// Namespace del módulo.

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
// Imports de ConstraintLayout para Compose y componentes Material3.

@Composable
fun AcoplamientoScreen(onBack: () -> Unit) {
    // Capa base con fondo.
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A2E))
    ) {
        // Lienzo de restricciones.
        ConstraintLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Referencias para anclar cada elemento.
            val (backButton, nave, status, chips, dockButton) = createRefs()

            // Botón Volver anclado arriba a la izquierda.
            TextButton(
                onClick = onBack,
                modifier = Modifier.constrainAs(backButton) {
                    top.linkTo(parent.top, margin = 40.dp)
                    start.linkTo(parent.start)
                }
            ) {
                Text("<= Volver", color = Color(0xFF4A90E2), fontSize = 24.sp)
            }

            // Nave centrada en el contenedor.
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE74C3C))
                    .testTag("ship_image")
                    .constrainAs(nave) {
                        centerTo(parent) // Centra en X e Y respecto al padre.
                    },
                contentAlignment = Alignment.Center
            ) {
                Text("🚀", fontSize = 72.sp)
            }

            // Panel de estado anclado arriba a la derecha.
            Surface(
                modifier = Modifier
                    .constrainAs(status) {
                        top.linkTo(parent.top, margin = 48.dp)
                        end.linkTo(parent.end)
                    }
                    .testTag("status_panel"),
                color = Color(0xFF16213E),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "ESTADO",
                        fontSize = 11.sp,
                        color = Color.Gray,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "Ok Listo",
                        fontSize = 18.sp,
                        color = Color(0xFF27AE60),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "98% óptimo",
                        fontSize = 12.sp,
                        color = Color.LightGray
                    )
                }
            }

            // Chips encadenados bajo la nave y centrados horizontalmente.
            Row(
                modifier = Modifier
                    .constrainAs(chips) {
                        top.linkTo(nave.bottom, margin = 32.dp)
                        centerHorizontallyTo(parent)
                    }
                    .testTag("status_chips"),
                horizontalArrangement = Arrangement.spacedBy(8.dp) // Separación entre chips.
            ) {
                StatusChip("Energía")
                StatusChip("Oxígeno")
                StatusChip("Combustible")
            }

            // Botón principal anclado al fondo y centrado en X.
            Button(
                onClick = { /* TODO: lógica de acoplar */ },
                modifier = Modifier
                    .constrainAs(dockButton) {
                        bottom.linkTo(parent.bottom, margin = 24.dp)
                        centerHorizontallyTo(parent)
                    }
                    .width(220.dp)
                    .height(56.dp)
                    .testTag("dock_button"),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE74C3C))
            ) {
                Text("Acoplar", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun StatusChip(text: String) {
    // Pastilla informativa con esquinas redondeadas.
    Surface(
        color = Color(0xFF16213E),
        shape = RoundedCornerShape(20.dp)
    ) {
        Text(
            text,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            fontSize = 13.sp,
            color = Color.White,
            fontWeight = FontWeight.Medium
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AcoplamientoScreenPreview() {
    // Preview con tema oscuro para consistencia visual.
    MaterialTheme(colorScheme = darkColorScheme()) {
        AcoplamientoScreen(onBack = {})
    }
}

