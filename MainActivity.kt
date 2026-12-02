package com.hcr2economyunlocked

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF202A35)
private val CardColor = Color(0xFF303E4C)
private val Orange = Color(0xFFFFA726)
private val Yellow = Color(0xFFFFD54F)
private val White = Color.White

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HCR2App()
        }
    }
}

enum class AppTab(val label: String, val emoji: String) {
    HOME("Início", "🏠"),
    GARAGE("Garagem", "🚗"),
    ECONOMY("Economia", "🪙"),
    PROGRESS("Progresso", "🏆"),
    OFFERS("Ofertas", "🎁")
}

@Composable
fun HCR2App() {
    var selectedTab by remember { mutableStateOf(AppTab.HOME) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Orange,
            secondary = Yellow,
            background = Background,
            surface = CardColor
        )
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(
                    containerColor = Color(0xFF18212B)
                ) {
                    AppTab.entries.forEach { tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            icon = {
                                Text(tab.emoji, fontSize = 19.sp)
                            },
                            label = {
                                Text(tab.label, fontSize = 10.sp)
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Orange,
                                selectedTextColor = Orange,
                                indicatorColor = CardColor,
                                unselectedIconColor = White,
                                unselectedTextColor = White
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
            ) {
                Header()

                when (selectedTab) {
                    AppTab.HOME -> HomeScreen()
                    AppTab.GARAGE -> GarageScreen()
                    AppTab.ECONOMY -> EconomyScreen()
                    AppTab.PROGRESS -> ProgressScreen()
                    AppTab.OFFERS -> OffersScreen()
                }
            }
        }
    }
}

@Composable
fun Header() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF18212B))
            .padding(20.dp)
    ) {
        Text(
            "HCR2",
            color = Orange,
            fontSize = 30.sp,
            fontWeight = FontWeight.Black
        )
        Text(
            "ECONOMYUNLOCKED",
            color = White,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            "COMPANION • v0.0.1 ALPHA",
            color = Yellow,
            fontSize = 11.sp
        )
    }
}

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            "Bem-vindo ao HCR2 Companion!",
            color = White,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "Seu centro de informações e planejamento.",
            color = Color.LightGray
        )

        InfoCard("🚗", "Sua garagem",
            "Organize seus veículos e personalizações.")

        InfoCard("🪙", "Central da economia",
            "Registre moedas, diamantes e recursos.")

        InfoCard("🏆", "Seu progresso",
            "Acompanhe suas metas e conquistas.")

        InfoCard("🎁", "Ofertas oficiais",
            "Acompanhe promoções divulgadas oficialmente.")

        InfoCard("⚙️", "Versão",
            "HCR2 EconomyUnlocked v0.0.1 Alpha.")
    }
}

@Composable
fun GarageScreen() {
    ScreenColumn("🚗 Minha garagem") {
        InfoCard("🏎️", "Veículos", "Catálogo pessoal de veículos.")
        InfoCard("🎨", "Personalização", "Organize pinturas e acessórios.")
        InfoCard("🔧", "Melhorias", "Planeje upgrades.")
        InfoCard("📋", "Coleção", "Registre seus veículos.")
    }
}

@Composable
fun EconomyScreen() {
    ScreenColumn("🪙 Central da economia") {
        InfoCard("🪙", "Moedas", "Registre seu saldo pessoal.")
        InfoCard("💎", "Diamantes", "Registre a quantidade que possui.")
        InfoCard("🎟️", "Ingressos", "Organize seus recursos.")
        InfoCard("📊", "Planejamento", "Defina metas de melhorias.")
    }
}

@Composable
fun ProgressScreen() {
    ScreenColumn("🏆 Meu progresso") {
        InfoCard("🏁", "Corridas", "Registre corridas concluídas.")
        InfoCard("🥇", "Conquistas", "Acompanhe suas metas.")
        InfoCard("📈", "Estatísticas", "Organize seus resultados.")
        InfoCard("🎯", "Objetivos", "Planeje suas próximas metas.")
    }
}

@Composable
fun OffersScreen() {
    ScreenColumn("🎁 Ofertas e promoções") {
        InfoCard("🏷️", "Promoções oficiais",
            "Acompanhe ofertas oficiais.")
        InfoCard("🛒", "Catálogo de itens",
            "Consulte informações e custos dos itens.")
        InfoCard("📢", "Novidades",
            "Área para futuras atualizações.")

        Text(
            "Aplicativo independente. Não modifica o jogo " +
                "original, não realiza compras e não concede itens.",
            color = Yellow,
            fontSize = 12.sp
        )
    }
}

@Composable
fun ScreenColumn(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            title,
            color = Orange,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )
        content()
    }
}

@Composable
fun InfoCard(
    emoji: String,
    title: String,
    description: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(emoji, fontSize = 32.sp)

            Spacer(Modifier.width(14.dp))

            Column {
                Text(
                    title,
                    color = White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    description,
                    color = Color.LightGray,
                    fontSize = 12.sp
                )
            }
        }
    }
}
