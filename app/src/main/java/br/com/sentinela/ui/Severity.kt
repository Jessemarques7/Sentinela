package br.com.sentinela.ui

import androidx.compose.ui.graphics.Color
import br.com.sentinela.ui.theme.Green
import br.com.sentinela.ui.theme.Orange
import br.com.sentinela.ui.theme.Red

enum class Severity(
    val label: String,
    val color: Color
) {
    CRITICA("Crítico", Red),
    ALERTA("Alerta", Orange),
    ESTAVEL("Estável", Green)
}
