package br.com.sentinela.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.sentinela.ui.theme.GrayText
import br.com.sentinela.ui.theme.WhiteText

@Composable
fun SectionHeader(
    title: String,
    subtitle: String
) {

    Column(
        modifier = Modifier.padding(bottom = 4.dp)
    ) {

        Text(
            title,
            color = WhiteText,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            subtitle,
            color = GrayText,
            fontSize = 13.sp
        )
    }
}

@Composable
fun StatusChip(
    label: String,
    color: androidx.compose.ui.graphics.Color
) {

    androidx.compose.material3.Surface(
        color = color.copy(alpha = 0.15f),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)
    ) {

        Text(
            label,
            color = color,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(
                horizontal = 10.dp,
                vertical = 4.dp
            )
        )
    }
}
