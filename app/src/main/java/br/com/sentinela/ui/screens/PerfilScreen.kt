package br.com.sentinela.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.sentinela.security.UsuarioMock
import br.com.sentinela.ui.components.BottomNav
import br.com.sentinela.ui.theme.Background
import br.com.sentinela.ui.theme.Blue
import br.com.sentinela.ui.theme.CardBorder
import br.com.sentinela.ui.theme.CardColor
import br.com.sentinela.ui.theme.GrayText
import br.com.sentinela.ui.theme.Green
import br.com.sentinela.ui.theme.Red
import br.com.sentinela.ui.theme.WhiteText

@Composable
fun PerfilScreen(
    selected: Int,
    onSelect: (Int) -> Unit,
    email: String,
    onLogout: () -> Unit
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

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(Blue.copy(alpha = 0.15f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        tint = Blue,
                        modifier = Modifier.size(44.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    UsuarioMock.nome,
                    color = WhiteText,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    UsuarioMock.funcao,
                    color = GrayText,
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            InfoRow(Icons.Default.Email, "E-mail", email)

            Spacer(modifier = Modifier.height(12.dp))

            InfoRow(Icons.Default.Badge, "Função", UsuarioMock.funcao)

            Spacer(modifier = Modifier.height(12.dp))

            InfoRow(
                icon = Icons.Default.Lock,
                label = "Sessão",
                value = "Protegida • senha com hash SHA-256",
                valueColor = Green
            )

            Spacer(modifier = Modifier.height(28.dp))

            OutlinedButton(
                onClick = onLogout,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Red),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Red)
            ) {

                Text(
                    "Sair",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun InfoRow(
    icon: ImageVector,
    label: String,
    value: String,
    valueColor: androidx.compose.ui.graphics.Color = WhiteText
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, CardBorder),
        colors = CardDefaults.cardColors(containerColor = CardColor)
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Box(
                modifier = Modifier
                    .size(38.dp)
                    .background(Blue.copy(alpha = 0.15f), CircleShape),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    icon,
                    contentDescription = null,
                    tint = Blue,
                    modifier = Modifier.size(20.dp)
                )
            }

            Column {

                Text(
                    label,
                    color = GrayText,
                    fontSize = 12.sp
                )

                Text(
                    value,
                    color = valueColor,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
