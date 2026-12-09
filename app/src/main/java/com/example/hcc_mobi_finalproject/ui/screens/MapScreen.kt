package com.example.hcc_mobi_finalproject.ui.screens
import android.content.Context
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.hcc_mobi_finalproject.MainViewModel
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.geojson.Point
import com.mapbox.maps.extension.compose.annotation.Marker
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.example.hcc_mobi_finalproject.data.entity.Shop
import com.mapbox.maps.extension.compose.style.standard.LightPresetValue
import com.mapbox.maps.extension.compose.style.standard.MapboxStandardStyle
import com.mapbox.maps.extension.compose.style.standard.rememberStandardStyleState
// ADDED (Jason) - state for the tapped shop + the details sheet
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.hcc_mobi_finalproject.componets.ShopDetailsSheet


/*
GOAL:
Add code to display a Mapbox map and center/zoom the map on the device's location (somewhere in HRM).
 */

@Composable
fun MapScreen(viewModel: MainViewModel) {
    val location = viewModel.currentLocation
    val shops = viewModel.shops //kamali added this
    var selectedShop by remember { mutableStateOf<Shop?>(null) }

    Log.d("MapScreen", "Rendering ${shops.size} shops")
    val darkMode = isSystemInDarkTheme()

    // loads shops into the viewmodel property
    viewModel.loadShopLocations() // Using your function you made to load the shops

    //assigns the property from the view model
    val shopList = viewModel.shops // Ideal
//    sampleShopList.add(Shop(
//        1,
//        "Whatever TCG Shop",
//        "9999 Road Rd",
//        "TCG",
//        "This is a TCG shop",
//        44.647401,
//        -63.590651))
//    sampleShopList.add(Shop(
//        1,
//        "Whoever Sports Card Shop",
//        "1111 Street St",
//        "Sports Cards",
//        "This is a Sports Card shop",
//        44.670036,
//        -63.577577))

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

            shopList.forEach { shop ->
                if (shop.category == "TCG" && viewModel.showTcg
                    || shop.category == "Sports" && viewModel.showSports
                )
                    Marker(
                        point = Point.fromLngLat(shop.longitude, shop.latitude),
                        text = shop.name,
                        // (jason) tapping shop marker opens details
                        onClick = { selectedShop = shop }
                    )
            }
        }
    }


    Column(
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.Bottom,
        modifier = Modifier.fillMaxSize()
    ){
        Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.Bottom,
            modifier = Modifier
                .background(color = Color(0x80000000))
                .padding(start = 15.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Show TCG shops",
                )
                Checkbox(
                    checked = viewModel.showTcg,
                    onCheckedChange = { viewModel.showTcg = it }
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End,
            ) {
                Text(
                    text = "Show Sports Card shops",
                )
                Checkbox(
                    checked = viewModel.showSports,
                    onCheckedChange = { viewModel.showSports = it }
                )
            }
        }
    }

    // (jason) bottom sheet
    selectedShop?.let { shop ->
        ShopDetailsSheet(
            shop = shop,
            isFavourite = viewModel.isFavourite(shop.id),
            onToggleFavourite = { viewModel.toggleFavourite(shop)},
            onDismiss = { selectedShop = null }
        )
    }


    /* TASK FOR KAMALI - Display a marker on the map for each point of interest (1.3)
    - call the function to get the shops list from method you chose inside MainViewModel
    - Inside the MapboxMap { } block, loop over the shop list (forEach).
    - For each shop, add a Marker(point = ...).
    - Use Point.fromLngLat(longitude, latitude). LONGITUDE COMES FIRST. Swapping them puts your markers in the ocean.
     */
}
