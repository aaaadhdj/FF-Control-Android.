package com.f3rdetendo.ffcontrol

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PanelScreen()
        }
    }
}

@Composable
fun PanelScreen() {
    val background = Color(0xFF080D18)
    val cyan = Color(0xFF00D9FF)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "FF CONTROL",
            color = cyan,
            fontSize = 30.sp
        )

        Text(
            "PAINEL DE CONTROLE",
            color = Color.White,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        PanelOption("Dashboard")
        PanelOption("Aim Assist — Simulação")
        PanelOption("ESP Radar — Demonstração")
        PanelOption("Sensitivity")

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "Recursos demonstrativos",
            color = Color.Gray,
            fontSize = 12.sp
        )
    }
}

@Composable
fun PanelOption(name: String) {
    var enabled by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF142238)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                name,
                color = Color.White,
                modifier = Modifier.weight(1f)
            )

            Switch(
                checked = enabled,
                onCheckedChange = { enabled = it }
            )
        }
    }
}
