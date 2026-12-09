package com.example.hcc_mobi_finalproject.componets

/*

    Mostly stolen from my weather app with some changes.

    Displays the app's top bar and bottom navigation bar, with 2 navigation items.
    Map is the home screen, and Favourites shows the saved shops.

    Location is requested via "LocationPermission.kt"

 */

import android.annotation.SuppressLint
import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hcc_mobi_finalproject.MainViewModel
import com.example.hcc_mobi_finalproject.R
import com.example.hcc_mobi_finalproject.ui.screens.FavouriteStore
import com.example.hcc_mobi_finalproject.ui.screens.FavouritesScreen
import com.example.hcc_mobi_finalproject.ui.screens.MapScreen
import com.example.hcc_mobi_finalproject.ui.screens.sampleFavourites
import com.example.hcc_mobi_finalproject.ui.theme.HCCMOBIFinalProjectTheme
import androidx.compose.runtime.LaunchedEffect

/*

    All the screens the bottom bar can go to.
    Add a line here to add another tab.

 */
enum class Screen(val label: String, @DrawableRes val icon: Int) {
    Map("Map", R.drawable.ic_map),
    Favourites("Favourites", R.drawable.ic_favourite),
}

/*

    Main app layout. Top bar, whatever screen is picked, then the bottom bar.

 */
@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun AppNavigation() {
    // remembers what screen your on, even if the phone gets rotated
    var currentScreen by rememberSaveable { mutableStateOf(Screen.Map) }

    val viewModel: MainViewModel = viewModel()

    // (jason) saved shops from the database turn into card format from Favourites screen
    val favourites = viewModel.favouriteShops.map { shop ->
        FavouriteStore(shop.id, shop.name, shop.address, shop.category)
    }

    // 5.3 (jason) reload favourites every time the favourites tab is opened
    // so shops saved from the map shop up
    LaunchedEffect(currentScreen) {
        if (currentScreen == Screen.Favourites) {
            viewModel.refreshFavourites()
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { AppTopBar() },
        bottomBar = {
            AppBottomBar(
                currentScreen = currentScreen,
                onScreenSelected = { currentScreen = it }
            )
        }
    ) { innerPadding ->
        when (currentScreen) {
            // map floats as a rounded card between the bars
            Screen.Map -> Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 12.dp, vertical = 8.dp)
                    .clip(RoundedCornerShape(24.dp))
            ) {
                MapScreen(viewModel)
            }

            // innerPadding stops the list from going under the bars
            Screen.Favourites -> Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                FavouritesScreen(
                    favourites = favourites,
                    onDelete = { shop ->
                        // TODO (5.2): delete this shop from db, then call
                        // viewModel.refreshFavourites() so the list + empty state update
                    }
                )
            }
        }
    }
}

/*

    Top bar, just shows the app name in bold.
    Pulls the name from strings.xml so it changes with the app branding.

 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar() {
    CenterAlignedTopAppBar(
        modifier = Modifier.clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)),
        title = {
            Text(
                text = stringResource(R.string.app_name),
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.SemiBold
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer,
            titleContentColor = MaterialTheme.colorScheme.onSurface
        )
    )
}

/*

    Bottom bar with rounded top corners.
    Makes a button for every screen in the Screen list.

 */
@Composable
fun AppBottomBar(
    currentScreen: Screen,
    onScreenSelected: (Screen) -> Unit
) {
    NavigationBar(
        modifier = Modifier.clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
    ) {
        Screen.entries.forEach { screen ->
            NavigationBarItem(
                selected = screen == currentScreen,
                onClick = { onScreenSelected(screen) },
                icon = {
                    Icon(
                        painter = painterResource(id = screen.icon),
                        contentDescription = screen.label
                    )
                },
                label = { Text(text = screen.label) }
            )
        }
    }
}

/*

    Preview so you can see the bars in Android Studio without running the app.

 */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AppNavigationPreview() {
    HCCMOBIFinalProjectTheme {
        AppNavigation()
    }
}

//Kamali was here,
//changed fontStyle to fontFamily and made the font serif
//changed font weight to semibold.