package br.com.sentinela.ui.screens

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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.SatelliteAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.sentinela.security.Seguranca
import br.com.sentinela.security.UsuarioMock
import br.com.sentinela.ui.theme.Background
import br.com.sentinela.ui.theme.Blue
import br.com.sentinela.ui.theme.CardBorder
import br.com.sentinela.ui.theme.CardColor
import br.com.sentinela.ui.theme.GrayText
import br.com.sentinela.ui.theme.Green
import br.com.sentinela.ui.theme.Red
import br.com.sentinela.ui.theme.WhiteText

@Composable
fun LoginScreen(
    onLoginSuccess: (String) -> Unit
) {

    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(Blue.copy(alpha = 0.15f), CircleShape),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    Icons.Default.SatelliteAlt,
                    contentDescription = null,
                    tint = Blue,
                    modifier = Modifier.size(32.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "SENTINELA",
                color = WhiteText,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Text(
                "Monitoramento de desastres por satélite",
                color = GrayText,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    erro = null
                },
                label = { Text("E-mail") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth(),
                colors = campoColors()
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = senha,
                onValueChange = {
                    senha = it
                    erro = null
                },
                label = { Text("Senha") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth(),
                colors = campoColors()
            )

            if (erro != null) {

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    erro!!,
                    color = Red,
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    erro = when {
                        email.isBlank() || senha.isBlank() -> "Preencha e-mail e senha"
                        !Seguranca.emailValido(email) -> "E-mail inválido"
                        UsuarioMock.autentica(email, senha) -> {
                            onLoginSuccess(email.trim())
                            null
                        }
                        else -> "Credenciais inválidas"
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Blue)
            ) {

                Text(
                    "Entrar",
                    color = WhiteText,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier
                    .background(CardColor, RoundedCornerShape(12.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Icon(
                    Icons.Default.Lock,
                    contentDescription = null,
                    tint = Green,
                    modifier = Modifier.size(16.dp)
                )

                Column {

                    Text(
                        "Acesso de demonstração",
                        color = WhiteText,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Text(
                        "admin@sentinela.com • sentinela123",
                        color = GrayText,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                "Senha protegida com hash SHA-256",
                color = GrayText,
                fontSize = 11.sp
            )
        }
    }
}

@Composable
private fun campoColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = Blue,
    unfocusedBorderColor = CardBorder,
    focusedTextColor = WhiteText,
    unfocusedTextColor = WhiteText,
    focusedLabelColor = Blue,
    unfocusedLabelColor = GrayText,
    cursorColor = Blue
)
