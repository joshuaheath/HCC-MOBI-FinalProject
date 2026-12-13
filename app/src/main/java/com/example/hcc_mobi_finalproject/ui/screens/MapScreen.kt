package com.example.hcc_mobi_finalproject.ui.screens

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.mapbox.maps.ViewAnnotationAnchor
import com.mapbox.maps.extension.compose.annotation.ViewAnnotation
import com.mapbox.maps.viewannotation.annotationAnchor
import com.mapbox.maps.viewannotation.geometry
import com.mapbox.maps.viewannotation.viewAnnotationOptions
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.hcc_mobi_finalproject.MainViewModel
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.geojson.Point
import com.mapbox.maps.extension.compose.annotation.Marker
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment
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
import com.example.hcc_mobi_finalproject.componets.FilterCheckbox
import com.example.hcc_mobi_finalproject.R
import com.example.hcc_mobi_finalproject.ui.theme.Burnt_Rose
import com.example.hcc_mobi_finalproject.ui.theme.Mint_Cream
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
                point = Point.fromLngLat(location.longitude, location.latitude),
                color = Burnt_Rose,
                innerColor = Mint_Cream,
                text = "You"
            )

            shopList.forEach { shop ->
                val isVisible = (shop.category == CATEGORY_TCG && viewModel.showTcg) ||
                        (shop.category == CATEGORY_SPORTS && viewModel.showSports)

                if (isVisible) { //kamali was here
                    val pin = if (shop.category == CATEGORY_TCG) R.drawable.marker_tcg
                    else R.drawable.marker_sports

                    ViewAnnotation(
                        options = viewAnnotationOptions {
                            geometry(Point.fromLngLat(shop.longitude, shop.latitude))
                            annotationAnchor { anchor(ViewAnnotationAnchor.BOTTOM) }
                            allowOverlap(true)
                        }
                    ) {
                        // (jason) tapping shop marker opens details
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.clickable { selectedShop = shop }
                        ) {
                            Text(
                                text = shop.name,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier
                                    .background(MaterialTheme.colorScheme.background, RoundedCornerShape(8.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                            Image(
                                painter = painterResource(pin),
                                contentDescription = shop.category
                            )
                        }
                    }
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
