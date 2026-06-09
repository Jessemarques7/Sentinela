package br.com.sentinela

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import br.com.sentinela.ui.screens.AbrigosScreen
import br.com.sentinela.ui.screens.AlertasScreen
import br.com.sentinela.ui.screens.LoginScreen
import br.com.sentinela.ui.screens.MapaScreen
import br.com.sentinela.ui.screens.PerfilScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme {

                var logado by remember { mutableStateOf(false) }
                var emailUsuario by remember { mutableStateOf("") }
                var selected by remember { mutableIntStateOf(0) }

                val onSelect: (Int) -> Unit = { selected = it }

                if (!logado) {

                    LoginScreen(
                        onLoginSuccess = { email ->
                            emailUsuario = email
                            selected = 0
                            logado = true
                        }
                    )
                } else {

                    when (selected) {
                        0 -> MapaScreen(selected, onSelect)
                        1 -> AbrigosScreen(selected, onSelect)
                        2 -> AlertasScreen(selected, onSelect)
                        else -> PerfilScreen(
                            selected = selected,
                            onSelect = onSelect,
                            email = emailUsuario,
                            onLogout = {
                                logado = false
                                selected = 0
                            }
                        )
                    }
                }
            }
        }
    }
}
