package br.com.sentinela.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import br.com.sentinela.ui.theme.Background
import br.com.sentinela.ui.theme.Blue
import br.com.sentinela.ui.theme.GrayText
import br.com.sentinela.ui.theme.WhiteText
import androidx.compose.material3.Icon
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

private data class NavItem(
    val label: String,
    val icon: ImageVector
)

private val navItems = listOf(
    NavItem("Mapa", Icons.Default.Map),
    NavItem("Abrigos", Icons.Default.Home),
    NavItem("Alertas", Icons.Default.Notifications),
    NavItem("Perfil", Icons.Default.Person)
)

@Composable
fun BottomNav(
    selected: Int,
    onSelect: (Int) -> Unit
) {

    NavigationBar(
        containerColor = Background
    ) {

        navItems.forEachIndexed { index, item ->

            NavigationBarItem(
                selected = selected == index,
                onClick = { onSelect(index) },
                icon = {
                    Icon(item.icon, null)
                },
                label = {
                    Text(item.label)
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = WhiteText,
                    selectedTextColor = WhiteText,
                    indicatorColor = Blue.copy(alpha = 0.25f),
                    unselectedIconColor = GrayText,
                    unselectedTextColor = GrayText
                )
            )
        }
    }
}
