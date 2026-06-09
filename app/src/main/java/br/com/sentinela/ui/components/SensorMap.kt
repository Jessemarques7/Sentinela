package br.com.sentinela.ui.components

import android.content.Context
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import br.com.sentinela.ui.theme.Green
import br.com.sentinela.ui.theme.Orange
import br.com.sentinela.ui.theme.Red
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

private data class Sensor(
    val lat: Double,
    val lon: Double,
    val color: Color,
    val titulo: String
)

private val sensores = listOf(
    Sensor(-23.5853, -46.6090, Green, "Parque do Ipiranga • Estável"),
    Sensor(-23.6015, -46.5945, Red, "Rio Tamanduateí • Crítico"),
    Sensor(-23.5882, -46.5795, Orange, "Vila Prudente • Alerta")
)

@Composable
fun SensorMap(
    modifier: Modifier = Modifier
) {

    val context = LocalContext.current

    val mapView = remember {

        Configuration.getInstance().userAgentValue = context.packageName

        MapView(context).apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)
            controller.setZoom(13.5)
            controller.setCenter(GeoPoint(-23.594, -46.595))

            sensores.forEach { sensor ->

                val marker = Marker(this)
                marker.position = GeoPoint(sensor.lat, sensor.lon)
                marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_CENTER)
                marker.icon = dotMarker(context, sensor.color.toArgb())
                marker.title = sensor.titulo
                overlays.add(marker)
            }
        }
    }

    DisposableEffect(Unit) {
        mapView.onResume()
        onDispose {
            mapView.onPause()
            mapView.onDetach()
        }
    }

    AndroidView(
        factory = { mapView },
        modifier = modifier
    )
}

private fun dotMarker(
    context: Context,
    color: Int
): Drawable {

    val density = context.resources.displayMetrics.density
    val sizePx = (16 * density).toInt()
    val strokePx = (2.5f * density).toInt()

    return GradientDrawable().apply {
        shape = GradientDrawable.OVAL
        setColor(color)
        setStroke(strokePx, android.graphics.Color.WHITE)
        setSize(sizePx, sizePx)
        setBounds(0, 0, sizePx, sizePx)
    }
}
