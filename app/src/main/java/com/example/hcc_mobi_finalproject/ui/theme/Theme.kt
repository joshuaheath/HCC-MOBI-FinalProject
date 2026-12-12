package com.example.hcc_mobi_finalproject.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Rose_Pink,
    secondary = Rose_Pink,
    tertiary = Slate_Grey,

    //HCC's color theme for dark mode
    onPrimary = Midnight_Violet,
    onSecondary = Midnight_Violet,
    onTertiary = Mint_Cream,
    primaryContainer = Deep_Twilight,
    onPrimaryContainer = Mint_Cream,
    secondaryContainer = Burnt_Rose,
    onSecondaryContainer = Mint_Cream,
    background = Midnight_Violet,
    onBackground = Mint_Cream,
    surface = Midnight_Violet,
    onSurface = Mint_Cream,
    surfaceVariant = Twilight_Haze,
    onSurfaceVariant = Mist_Grey,
    surfaceContainerLowest = Deep_Night,
    surfaceContainerLow = Ink_Violet,
    surfaceContainer = Dusk_Violet,
    surfaceContainerHigh = Twilight_Haze,
    surfaceContainerHighest = Evening_Violet,
    outline = Slate_Grey,
    outlineVariant = Shadow_Violet
)

private val LightColorScheme = lightColorScheme(
    primary = Midnight_Violet,
    secondary = Deep_Twilight,
    tertiary = Mint_Cream,

    //HCC's color theme (took over lightcolorscheme)
    onPrimary = Mint_Cream,
    onSecondary = Mint_Cream,
    onTertiary = Midnight_Violet,
    primaryContainer = Deep_Twilight,
    onPrimaryContainer = Mint_Cream,
    secondaryContainer = Blush_Pink,
    onSecondaryContainer = Burnt_Rose,
    background = Mint_Cream,
    onBackground = Midnight_Violet,
    surface = Mint_Cream,
    onSurface = Midnight_Violet,
    surfaceVariant = Frost_Mint,
    onSurfaceVariant = Storm_Grey,
    surfaceContainerLowest = Pure_White,
    surfaceContainerLow = Pale_Mint,
    surfaceContainer = Soft_Mint,
    surfaceContainerHigh = Frost_Mint,
    surfaceContainerHighest = Cool_Mint,
    outline = Slate_Grey,
    outlineVariant = Silver_Mint
)

@Composable
fun HCCMOBIFinalProjectTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
//Kamali was here

//hi Kamali
// -Kiera