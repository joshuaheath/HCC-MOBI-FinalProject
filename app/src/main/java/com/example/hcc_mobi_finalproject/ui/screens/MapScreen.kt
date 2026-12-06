package com.example.hcc_mobi_finalproject.ui.screens
import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.room3.Room
import com.example.hcc_mobi_finalproject.MainViewModel
import com.example.hcc_mobi_finalproject.data.AppDatabase
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.geojson.Point
import com.mapbox.maps.extension.compose.annotation.Marker
import androidx.compose.foundation.isSystemInDarkTheme
import com.mapbox.maps.extension.compose.style.standard.LightPresetValue
import com.mapbox.maps.extension.compose.style.standard.MapboxStandardStyle
import com.mapbox.maps.extension.compose.style.standard.rememberStandardStyleState
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.hcc_mobi_finalproject.data.entity.Shop
import com.example.hcc_mobi_finalproject.data.mockShops
import com.example.hcc_mobi_finalproject.componets.ShopDetailsSheet


/*
GOAL:
Add code to display a Mapbox map and center/zoom the map on the device's location (somewhere in HRM).
 */

@Composable
fun MapScreen(viewModel: MainViewModel) {

    val location = viewModel.currentLocation
    val darkMode = isSystemInDarkTheme()
    // which shop is tapped. null for nothing selected
    var selectedShop by remember { mutableStateOf<Shop?>(null) }
    location?.let {
        MapboxMap(
            Modifier.fillMaxSize(), mapViewportState = rememberMapViewportState {
                setCameraOptions {
                    zoom(12.5)
                    center(Point.fromLngLat(location.longitude, location.latitude))
                    pitch(0.0)
                    bearing(0.0)
                }
            },
            // hides the distance ruler in the top corner
            scaleBar = { },
            // night lighting in dark mode, normal daytime map in light mode
            style = {
                MapboxStandardStyle(
                    standardStyleState = rememberStandardStyleState {
                        configurationsState.apply {
                            lightPreset = if (darkMode) LightPresetValue.NIGHT else LightPresetValue.DAY
                        }
                    }
                )
            }
        ) {
            Marker(
                point = Point.fromLngLat(location.longitude, location.latitude)
            )
            // to do: delete mockShops and replace with final shop list
            mockShops.forEach { shop ->
                Marker(
                    point = Point.fromLngLat(shop.longitude, shop.latitude),
                    text = shop.name,
                    onClick = {
                        Log.d("MarkerInfo", "Tapped: ${shop.name} (id ${shop.id})")
                        selectedShop = shop
                    }
                )
            }
        }

        selectedShop?.let { shop ->
            ShopDetailsSheet(
                shop = shop,
                onDismiss = { selectedShop = null }
            )
        }
    }

    Column() {

    }

    /* TASK FOR KAMALI - Display a marker on the map for each point of interest (1.3)
    - call the function to get the shops list from method you chose inside MainViewModel
    - Inside the MapboxMap { } block, loop over the shop list (forEach).
    - For each shop, add a Marker(point = ...).
    - Use Point.fromLngLat(longitude, latitude). LONGITUDE COMES FIRST. Swapping them puts your markers in the ocean.
     */
}
