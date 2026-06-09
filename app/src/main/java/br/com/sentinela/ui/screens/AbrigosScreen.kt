package br.com.sentinela.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.sentinela.ui.components.AbrigoCard
import br.com.sentinela.ui.components.BottomNav
import br.com.sentinela.ui.components.SectionHeader
import br.com.sentinela.ui.theme.Background

private data class Abrigo(
    val nome: String,
    val endereco: String,
    val ocupados: Int,
    val capacidade: Int
)

private val abrigos = listOf(
    Abrigo("Ginásio Municipal Ipiranga", "Rua Bom Pastor, 822", 340, 400),
    Abrigo("CEU Heliópolis", "Estrada das Lágrimas, 2385", 285, 290),
    Abrigo("Escola Estadual Vila Prudente", "Av. Prof. Luiz Ignácio, 120", 180, 250),
    Abrigo("Centro Comunitário Sacomã", "Rua do Lago, 45", 95, 300)
)

@Composable
fun AbrigosScreen(
    selected: Int,
    onSelect: (Int) -> Unit
) {

    Scaffold(
        containerColor = Background,
        bottomBar = {
            BottomNav(selected, onSelect)
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item {

                SectionHeader(
                    title = "Abrigos",
                    subtitle = "${abrigos.size} unidades • região afetada"
                )
            }

            items(abrigos.size) { index ->

                val abrigo = abrigos[index]

                AbrigoCard(
                    nome = abrigo.nome,
                    endereco = abrigo.endereco,
                    ocupados = abrigo.ocupados,
                    capacidade = abrigo.capacidade
                )
            }
        }
    }
}
