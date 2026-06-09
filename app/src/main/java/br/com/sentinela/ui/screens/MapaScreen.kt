package br.com.sentinela.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.SatelliteAlt
import androidx.compose.material.icons.filled.Thunderstorm
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.sentinela.ui.components.BottomNav
import br.com.sentinela.ui.components.MetricCard
import br.com.sentinela.ui.components.SensorMap
import br.com.sentinela.ui.theme.Background
import br.com.sentinela.ui.theme.Blue
import br.com.sentinela.ui.theme.CardBorder
import br.com.sentinela.ui.theme.CardColor
import br.com.sentinela.ui.theme.GrayText
import br.com.sentinela.ui.theme.Green
import br.com.sentinela.ui.theme.Orange
import br.com.sentinela.ui.theme.Red
import br.com.sentinela.ui.theme.WhiteText

@Composable
fun MapaScreen(
    selected: Int,
    onSelect: (Int) -> Unit
) {

    Scaffold(
        containerColor = Background,
        bottomBar = {
            BottomNav(selected, onSelect)
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            "SENTINELA",
                            color = WhiteText,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )

                        Spacer(modifier = Modifier.size(8.dp))

                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .background(Green, CircleShape)
                        )
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = GrayText,
                            modifier = Modifier.size(14.dp)
                        )

                        Spacer(modifier = Modifier.size(4.dp))

                        Text(
                            "São Paulo • atualizado agora",
                            color = GrayText,
                            fontSize = 13.sp
                        )
                    }
                }

                Surface(
                    color = Red.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(12.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 8.dp
                        )
                    ) {

                        Icon(
                            Icons.Default.Warning,
                            contentDescription = null,
                            tint = Red,
                            modifier = Modifier.size(14.dp)
                        )

                        Spacer(modifier = Modifier.size(5.dp))

                        Text(
                            "3 críticos",
                            color = Red,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(380.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .border(
                        1.dp,
                        CardBorder,
                        RoundedCornerShape(20.dp)
                    )
            ) {

                SensorMap(
                    modifier = Modifier.fillMaxSize()
                )

                Surface(
                    color = CardColor.copy(alpha = 0.9f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 6.dp
                        )
                    ) {

                        Icon(
                            Icons.Default.SatelliteAlt,
                            contentDescription = null,
                            tint = Blue,
                            modifier = Modifier.size(14.dp)
                        )

                        Spacer(modifier = Modifier.size(5.dp))

                        Text(
                            "Satélite",
                            color = WhiteText,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                Surface(
                    color = CardColor.copy(alpha = 0.9f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(12.dp)
                ) {

                    Row(
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 8.dp
                        ),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {

                        LegendItem(Green, "Estável")
                        LegendItem(Orange, "Alerta")
                        LegendItem(Red, "Crítico")
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "Fonte: observação da Terra · NASA · ESA · Disaster Charter",
                color = GrayText,
                fontSize = 11.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "Indicadores",
                color = WhiteText,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                MetricCard(
                    value = "83",
                    unit = "%",
                    label = "Nível água",
                    icon = Icons.Default.WaterDrop,
                    color = Blue,
                    modifier = Modifier.weight(1f)
                )

                MetricCard(
                    value = "62",
                    unit = "mm/h",
                    label = "Chuva",
                    icon = Icons.Default.Thunderstorm,
                    color = Orange,
                    modifier = Modifier.weight(1f)
                )

                MetricCard(
                    value = "430",
                    unit = "ppm",
                    label = "Qualidade ar",
                    icon = Icons.Default.Air,
                    color = Red,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun LegendItem(
    color: Color,
    label: String
) {

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(8.dp)
                .background(color, CircleShape)
        )

        Spacer(modifier = Modifier.size(5.dp))

        Text(
            label,
            color = GrayText,
            fontSize = 12.sp
        )
    }
}
