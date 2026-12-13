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
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.foundation.layout.*
import com.example.hcc_mobi_finalproject.componets.ShopDetailsSheet
import com.example.hcc_mobi_finalproject.componets.FilterCheckbox
import com.example.hcc_mobi_finalproject.R
import com.example.hcc_mobi_finalproject.ui.theme.Burnt_Rose
import com.example.hcc_mobi_finalproject.ui.theme.Deep_Twilight
import com.example.hcc_mobi_finalproject.ui.theme.Midnight_Violet
import com.example.hcc_mobi_finalproject.ui.theme.Mint_Cream
import com.example.hcc_mobi_finalproject.ui.theme.Slate_Grey
import com.example.hcc_mobi_finalproject.data.CATEGORY_SPORTS
import com.example.hcc_mobi_finalproject.data.CATEGORY_TCG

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
                val isVisible = (shop.category == CATEGORY_TCG && viewModel.showTcg) ||
                        (shop.category == CATEGORY_SPORTS && viewModel.showSports)

                if (isVisible) { //kamali was here
                    val markerColor = when (shop.category) {
                        CATEGORY_TCG -> Deep_Twilight
                        CATEGORY_SPORTS -> Slate_Grey
                        else -> Slate_Grey
                    }

                    Marker(
                        point = Point.fromLngLat(shop.longitude, shop.latitude),
                        innerColor = Mint_Cream,
                        color = markerColor,
                        text = shop.name,
                        // (jason) tapping shop marker opens details
                        onClick = { selectedShop = shop }
                    )
                }
            }
        }
    }


    Column(
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.Bottom,
        modifier = Modifier.fillMaxSize()
    ){
        FilterCheckbox(
            checked = viewModel.showTcg,
            onCheckedChange = { viewModel.showTcg = it },
            iconId = R.drawable.filter_tcg_icon,
        )
        FilterCheckbox(
            checked = viewModel.showSports,
            onCheckedChange = { viewModel.showSports = it },
            iconId = R.drawable.filter_sports_icon
        )
        Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.Bottom,
            modifier = Modifier
                .background(color = Color(0x80000000))
                .padding(start = 15.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(15.dp)
                        .background(Deep_Twilight,  CircleShape)
                )
                Spacer(modifier = Modifier.width(8.dp))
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
                Box(
                    modifier = Modifier
                        .size(15.dp)
                        .background(Slate_Grey,  CircleShape)
                )
                Spacer(modifier = Modifier.width(8.dp))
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
}
