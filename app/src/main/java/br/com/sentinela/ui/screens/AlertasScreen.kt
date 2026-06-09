package br.com.sentinela.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.sentinela.ui.Severity
import br.com.sentinela.ui.components.AlertCard
import br.com.sentinela.ui.components.BottomNav
import br.com.sentinela.ui.components.SectionHeader
import br.com.sentinela.ui.theme.Background

private data class Alerta(
    val titulo: String,
    val descricao: String,
    val hora: String,
    val severidade: Severity
)

private val alertas = listOf(
    Alerta("Enchente crítica — Ipiranga", "Nível do rio ultrapassou 83% da cota", "14:32", Severity.CRITICA),
    Alerta("Deslizamento — Heliópolis", "Movimentação de solo detectada na encosta", "13:58", Severity.CRITICA),
    Alerta("Chuva forte — Vila Prudente", "62 mm/h registrados nas últimas 2 horas", "13:10", Severity.ALERTA),
    Alerta("Alagamento — Sacomã", "Via parcialmente interditada", "12:45", Severity.ALERTA),
    Alerta("Situação normalizada — Centro", "Níveis voltaram ao normal", "11:20", Severity.ESTAVEL)
)

@Composable
fun AlertasScreen(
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
                    title = "Alertas",
                    subtitle = "Detectados via monitoramento por satélite"
                )
            }

            items(alertas.size) { index ->

                val alerta = alertas[index]

                AlertCard(
                    title = alerta.titulo,
                    description = alerta.descricao,
                    time = alerta.hora,
                    severity = alerta.severidade
                )
            }
        }
    }
}
