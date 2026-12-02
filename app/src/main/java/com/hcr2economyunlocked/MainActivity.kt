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

private val DarkBackground = Color(0xFF121212)
private val CardBackground = Color(0xFF222222)
private val AccentColor = Color(0xFFFFB300)
private val MainText = Color(0xFFFFFFFF)
private val SecondaryText = Color(0xFFAAAAAA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            HCR2App()
        }
    }
}

@Composable
fun HCR2App() {
    var selectedTab by remember { mutableIntStateOf(0) }

    val tabs = listOf(
        "Início",
        "Garagem",
        "Economia",
        "Progresso",
        "Ofertas"
    )

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = AccentColor,
            background = DarkBackground,
            surface = CardBackground
        )
    ) {
        Scaffold(
            containerColor = DarkBackground,
            bottomBar = {
                NavigationBar(
                    containerColor = CardBackground
                ) {
                    tabs.forEachIndexed { index, title ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = {
                                Text(
                                    listOf("⌂", "🚗", "🪙", "🏆", "🎁")[index],
                                    fontSize = 19.sp
                                )
                            },
                            label = { Text(title) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = AccentColor,
                                selectedTextColor = AccentColor,
                                indicatorColor = Color(0xFF493A17),
                                unselectedTextColor = SecondaryText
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
                    .padding(16.dp)
            ) {
                Text(
                    text = "HCR2 EconomyUnlocked",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = AccentColor
                )

                Text(
                    text = "Versão 0.0.1 Alpha",
                    color = SecondaryText,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(22.dp))

                when (selectedTab) {
                    0 -> HomeScreen()
                    1 -> GarageScreen()
                    2 -> EconomyScreen()
                    3 -> ProgressScreen()
                    4 -> OffersScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Text(
        "Bem-vindo!",
        color = MainText,
        fontSize = 25.sp,
        fontWeight = FontWeight.Bold
    )

    Spacer(modifier = Modifier.height(12.dp))

    InfoCard(
        "Painel principal",
        "Acompanhe suas informações e organize sua evolução no Hill Climb Racing 2."
    )

    InfoCard(
        "Garagem",
        "Consulte seus veículos e organize suas informações."
    )

    InfoCard(
        "Economia",
        "Acompanhe seus registros de moedas, gemas e outros recursos."
    )

    InfoCard(
        "Aviso",
        "Este é um aplicativo complementar independente. Ele não altera o jogo original."
    )
}

@Composable
fun GarageScreen() {
    Text(
        "Minha garagem",
        color = MainText,
        fontSize = 25.sp,
        fontWeight = FontWeight.Bold
    )

    Spacer(modifier = Modifier.height(12.dp))

    InfoCard(
        "Veículos",
        "Espaço para organizar seus veículos favoritos."
    )

    InfoCard(
        "Melhorias",
        "Registre as melhorias que deseja acompanhar."
    )

    InfoCard(
        "Configurações",
        "Organize suas anotações sobre a garagem."
    )
}

@Composable
fun EconomyScreen() {
    Text(
        "Economia",
        color = MainText,
        fontSize = 25.sp,
        fontWeight = FontWeight.Bold
    )

    Spacer(modifier = Modifier.height(12.dp))

    InfoCard(
        "Moedas",
        "Registre a quantidade de moedas que você possui."
    )

    InfoCard(
        "Gemas",
        "Organize suas anotações sobre gemas."
    )

    InfoCard(
        "Recursos",
        "Acompanhe seus registros de recursos do jogo."
    )
}

@Composable
fun ProgressScreen() {
    Text(
        "Meu progresso",
        color = MainText,
        fontSize = 25.sp,
        fontWeight = FontWeight.Bold
    )

    Spacer(modifier = Modifier.height(12.dp))

    InfoCard(
        "Evolução",
        "Acompanhe suas metas e conquistas."
    )

    InfoCard(
        "Objetivos",
        "Organize os próximos objetivos que deseja alcançar."
    )

    InfoCard(
        "Histórico",
        "Espaço para registrar seu progresso."
    )
}

@Composable
fun OffersScreen() {
    Text(
        "Ofertas",
        color = MainText,
        fontSize = 25.sp,
        fontWeight = FontWeight.Bold
    )

    Spacer(modifier = Modifier.height(12.dp))

    InfoCard(
        "Ofertas disponíveis",
        "Área reservada para registrar e consultar ofertas."
    )

    InfoCard(
        "Aviso",
        "Este aplicativo não realiza compras nem acessa sua conta do jogo."
    )
}

@Composable
fun InfoCard(
    title: String,
    description: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardBackground
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = title,
                color = AccentColor,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = description,
                color = MainText,
                fontSize = 14.sp
            )
        }
    }
}
