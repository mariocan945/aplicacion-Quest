package com.ifcd61.layoutquest

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MenuScreen(onNavigate: (String) -> Unit) {
    Surface(modifier = Modifier.fillMaxSize()) { // Contenedor Surface
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1A1A2E))
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Layout Quest",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Text(
                "Rutas Espaciales",
                fontSize = 16.sp,
                color = Color.Gray,
                modifier = Modifier.padding(bottom = 48.dp)
            )

            MenuButton("Misión 1: Hangar", Color(0xFF4A90E2)) { onNavigate("hangar") }
            MenuButton("Misión 2: Cabina", Color(0xFF9B59B6)) { onNavigate("cabina") }
            MenuButton("Misión 3: Carga Útil", Color(0xFF27AE60)) { onNavigate("carga") }
            MenuButton("Misión 4: Acoplamiento", Color(0xFFE74C3C)) { onNavigate("acoplamiento") }
        }
    }
}

@Composable
fun MenuButton(text: String, color: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth(0.85f)
            .padding(vertical = 8.dp)
            .height(56.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color)
    ) {
        Text(
            text,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MenuScreenPreview() {
    MaterialTheme(colorScheme = darkColorScheme()) {
        MenuScreen(onNavigate = {}) 
    }
}
