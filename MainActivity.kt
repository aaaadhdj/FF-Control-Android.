package com.f3rdetendo.ffcontrol

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF070B14)
private val Panel = Color(0xFF101A2B)
private val Blue = Color(0xFF168BFF)
private val Cyan = Color(0xFF20D9F5)
private val Muted = Color(0xFF8EA4C2)
private val MainText = Color(0xFFEAF4FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FFControlApp() }
    }
}

@Composable
fun FFControlApp() {
    var page by remember { mutableStateOf("Dashboard") }
    var aimDemo by remember { mutableStateOf(false) }
    var radarDemo by remember { mutableStateOf(true) }
    var smooth by remember { mutableFloatStateOf(45f) }
    var general by remember { mutableFloatStateOf(100f) }
    var redDot by remember { mutableFloatStateOf(90f) }
    var scope2 by remember { mutableFloatStateOf(85f) }
    var scope4 by remember { mutableFloatStateOf(75f) }
    var profileMessage by remember { mutableStateOf("Nenhum perfil aplicado.") }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Blue,
        secondary = Cyan, onBackground = MainText, onSurface = MainText
    )) {
        Column(
            modifier = Modifier.fillMaxSize().background(Bg)
                .statusBarsPadding().navigationBarsPadding()
        ) {
            Column(Modifier.padding(horizontal = 18.dp, vertical = 12.dp)) {
                Text("F R 3 D E T E N D O", color = Cyan, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("FF CONTROL", color = MainText, fontSize = 26.sp, fontWeight = FontWeight.Black)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(7.dp).background(Color(0xFF64E6B6), CircleShape))
                    Spacer(Modifier.width(7.dp))
                    Text("PAINEL ONLINE • DEMO INDEPENDENTE", color = Muted, fontSize = 10.sp)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                listOf("Dashboard", "Aim Demo", "ESP Radar", "Sens.", "Ajustes").forEach { item ->
                    val selected = page == item
                    TextButton(
                        onClick = { page = item },
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(horizontal = 2.dp, vertical = 7.dp)
                    ) {
                        Text(item, color = if (selected) Cyan else Muted, fontSize = 10.sp,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)
                    }
                }
            }
            HorizontalDivider(color = Color(0xFF173B61))

            Column(
                modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                when (page) {
                    "Dashboard" -> {
                        Text("Dashboard", color = MainText, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        Text("Visão geral do painel e acesso rápido.", color = Muted)
                        Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                            StatCard("APLICATIVO", "Android", Modifier.weight(1f))
                            StatCard("CONEXÃO COM JOGO", "Desativada", Modifier.weight(1f))
                        }
                        PanelCard {
                            Text("Bem-vindo ao FF Control", color = MainText, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            Text("Interface gamer independente com configurações de demonstração e radar fictício.", color = Muted)
                            Spacer(Modifier.height(12.dp))
                            Text("MÓDULOS DISPONÍVEIS", color = Cyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Text("• Aim Assist Demo\n• ESP Radar fictício\n• Sensibilidade\n• Configurações", color = MainText, lineHeight = 23.sp)
                        }
                        Notice()
                    }
                    "Aim Demo" -> {
                        Text("Aim Assist • Demo", color = MainText, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                        PanelCard {
                            Text("Controles visuais de demonstração. Não interagem com o Free Fire.", color = Muted)
                            SettingSwitch("Ativar indicador demonstrativo", aimDemo) { aimDemo = it }
                            Text("Suavidade visual: ${smooth.toInt()}%", color = Cyan)
                            Slider(value = smooth, onValueChange = { smooth = it }, valueRange = 1f..100f)
                            Text(if (aimDemo) "STATUS: DEMONSTRAÇÃO ATIVA" else "STATUS: DESATIVADO",
                                color = if (aimDemo) Color(0xFF64E6B6) else Muted, fontWeight = FontWeight.Bold)
                        }
                        Notice()
                    }
                    "ESP Radar" -> {
                        Text("ESP • Radar simulado", color = MainText, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                        PanelCard {
                            Text("Marcadores fictícios; nenhum jogador real é detectado.", color = Muted)
                            SettingSwitch("Mostrar marcadores de exemplo", radarDemo) { radarDemo = it }
                            if (radarDemo) FakeRadar()
                            Text("● Você   ● Marcadores fictícios", color = Muted, fontSize = 11.sp)
                        }
                        Notice()
                    }
                    "Sens." -> {
                        Text("Sensibilidade", color = MainText, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                        PanelCard {
                            SensitivityControl("Geral", general) { general = it }
                            SensitivityControl("Red Dot", redDot) { redDot = it }
                            SensitivityControl("Mira 2x", scope2) { scope2 = it }
                            SensitivityControl("Mira 4x", scope4) { scope4 = it }
                            Button(
                                onClick = { profileMessage = "Perfil demonstrativo aplicado nesta sessão." },
                                colors = ButtonDefaults.buttonColors(containerColor = Blue)
                            ) { Text("Aplicar perfil de demonstração") }
                            Text(profileMessage, color = Cyan, fontSize = 12.sp)
                        }
                    }
                    else -> {
                        Text("Configurações", color = MainText, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                        PanelCard {
                            Text("Tema: Midnight Black • Electric Blue • Cyan", color = Cyan)
                            Text("Versão 1.0 • Android • Interface independente", color = Muted)
                            Text("Sem permissões especiais e sem conexão com o jogo.", color = Muted)
                        }
                    }
                }
            }
            Text(
                "FF CONTROL • ANDROID EDITION • V1.0",
                color = Color(0xFF607894), fontSize = 9.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally).padding(8.dp)
            )
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier.background(Panel, RoundedCornerShape(12.dp)).padding(13.dp)) {
        Text(label, color = Muted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(7.dp))
        Text(value, color = MainText, fontSize = 15.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun PanelCard(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp))
            .border(1.dp, Color(0xFF173B61), RoundedCornerShape(14.dp)).padding(17.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        content = content
    )
}

@Composable
private fun SettingSwitch(label: String, checked: Boolean, onChecked: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(label, color = MainText, modifier = Modifier.weight(1f), fontSize = 13.sp)
        Switch(checked = checked, onCheckedChange = onChecked)
    }
}

@Composable
private fun SensitivityControl(label: String, value: Float, onChange: (Float) -> Unit) {
    Column {
        Text("$label: ${value.toInt()}", color = MainText, fontSize = 13.sp)
        Slider(value = value, onValueChange = onChange, valueRange = 0f..200f)
    }
}

@Composable
private fun FakeRadar() {
    Canvas(
        modifier = Modifier.fillMaxWidth().height(260.dp).padding(8.dp)
            .background(Color(0xFF07111D), RoundedCornerShape(12.dp))
    ) {
        val c = Offset(size.width / 2f, size.height / 2f)
        val radius = size.minDimension * .42f
        listOf(.32f, .66f, 1f).forEach {
            drawCircle(Color(0xFF1B5278), radius * it, center = c, style = androidx.compose.ui.graphics.drawscope.Stroke(1.dp.toPx()))
        }
        drawLine(Color(0xFF1B5278), Offset(c.x, 0f), Offset(c.x, size.height), 1.dp.toPx())
        drawLine(Color(0xFF1B5278), Offset(0f, c.y), Offset(size.width, c.y), 1.dp.toPx())
        drawCircle(Cyan, 6.dp.toPx(), Offset(c.x, c.y))
        drawCircle(Color(0xFFFFB84D), 5.dp.toPx(), Offset(c.x - radius * .55f, c.y - radius * .42f))
        drawCircle(Color(0xFFFF6B8A), 5.dp.toPx(), Offset(c.x + radius * .48f, c.y - radius * .25f))
        drawCircle(Color(0xFFFFB84D), 5.dp.toPx(), Offset(c.x + radius * .2f, c.y + radius * .68f))
        drawCircle(Color(0xFFFF6B8A), 5.dp.toPx(), Offset(c.x - radius * .35f, c.y + radius * .52f))
    }
}

@Composable
private fun Notice() {
    Column(
        Modifier.fillMaxWidth().background(Color(0xFF211B12), RoundedCornerShape(10.dp))
            .border(1.dp, Color(0xFF80602A), RoundedCornerShape(10.dp)).padding(13.dp)
    ) {
        Text("AVISO DE SEGURANÇA", color = Color(0xFFF2CD8B), fontWeight = FontWeight.Bold, fontSize = 11.sp)
        Text("Este aplicativo é apenas uma interface demonstrativa. Não altera o jogo, não automatiza mira e não rastreia jogadores reais.", color = Color(0xFFF2CD8B), fontSize = 11.sp)
    }
}
