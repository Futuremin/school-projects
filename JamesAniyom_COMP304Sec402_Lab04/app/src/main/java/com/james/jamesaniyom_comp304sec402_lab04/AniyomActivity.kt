package com.james.jamesaniyom_comp304sec402_lab04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.CameraPosition
import com.google.maps.android.compose.*
import com.james.jamesaniyom_comp304sec402_lab04.ui.theme.JamesAniyom_COMP304Sec402_Lab04Theme

class AniyomActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val item = intent.getStringExtra("item") ?: "Unknown"
        val location = getLocationForItem(item)

        setContent {
            JamesAniyom_COMP304Sec402_Lab04Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MapScreen(location, item)
                }
            }
        }
    }

    private fun getLocationForItem(item: String): LatLng {
        return when (item) {
            // Japanese Restaurants in Toronto
            "Sushi Kaji" -> LatLng(43.6265, -79.5383)
            "Yasu" -> LatLng(43.6543, -79.4027)
            "Guu Izakaya" -> LatLng(43.6611, -79.3845)
            "Gyubee Japanese BBQ" -> LatLng(43.6548, -79.3883)

            // Korean Restaurants in Toronto
            "Buk Chang Dong Soon Tofu" -> LatLng(43.6621, -79.4014)
            "Korean Village Restaurant" -> LatLng(43.6620, -79.4012)
            "Daldongnae Korean BBQ" -> LatLng(43.6605, -79.3982)
            "Arisu Korean BBQ" -> LatLng(43.6624, -79.4018)

            // Clubs in Toronto
            "DEPARTMENT" -> LatLng(43.6520, -79.3793)
            "CODA" -> LatLng(43.6659, -79.4096)
            "REBEL" -> LatLng(43.6418, -79.3544)
            "FUTURE" -> LatLng(43.6490, -79.3913)

            else -> LatLng(43.6532, -79.3832)
        }
    }
}

@Composable
fun MapScreen(location: LatLng, title: String) {
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(location, 15f)
    }

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState
    ) {
        Marker(
            state = MarkerState(position = location),
            title = title,
            snippet = "Explore this location"
        )
    }
}
