package com.example.hcc_mobi_finalproject.ui.screens

/*

    Favourites screen. Shows all the shops the user has saved.

    Each shop gets a card with a delete button. If nothing is saved
    it shows an empty message instead of a blank screen.

    Uses fake shops for now until the database is set up.

 */

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.hcc_mobi_finalproject.R
import com.example.hcc_mobi_finalproject.ui.theme.HCCMOBIFinalProjectTheme

/*

    The info we show for each saved shop.
    Once the database is set up this will come from the shop table instead.

 */
data class FavouriteStore(
    val id: Int,
    val name: String,
    val address: String,
    val category: String
)

// real shops so theres something to look at, swap for the database later
val sampleFavourites = listOf(
    FavouriteStore(1, "EB Games", "Halifax Shopping Centre", "TCG"),
    FavouriteStore(2, "WaveBreak Trading Cards & Collectibles", "5687 West St, Suite 280", "TCG"),
    FavouriteStore(3, "The Deck Box", "1980 Brunswick St", "TCG"),
    FavouriteStore(4, "Strictly Singles Sports Cards", "3200 Kempt Rd #104", "Sports cards"),
    FavouriteStore(5, "HFX Games & Collectibles", "380 Pleasant St, Dartmouth", "TCG"),
    FavouriteStore(6, "Brewed Battles", "2959 Oxford St", "TCG"),
    FavouriteStore(7, "East Coast Trading Cards", "3476 Wolfe Crescent #3 (no storefront)", "Sports cards"),
    FavouriteStore(8, "D&M Sportscards Ltd", "201 Chain Lake Dr", "Sports cards"),
    FavouriteStore(9, "Fact Or Fiction Games", "163 Portland St, Dartmouth", "TCG"),
    FavouriteStore(10, "Strange Adventures Comics & Curiosities", "5110 Prince St", "TCG"),
    FavouriteStore(11, "782 Sports Cards", "169 Main St, Dartmouth", "Sports cards"),
    FavouriteStore(12, "EB Games", "201 Chain Lake Dr", "TCG"),
    FavouriteStore(13, "EB Games", "Mic Mac Mall, Dartmouth", "TCG"),
    FavouriteStore(14, "Monster Comic Lounge", "2089 Gottingen St", "TCG"),
    FavouriteStore(15, "Halifax Marriott Harbourfront Hotel", "1919 Upper Water St", "Event"),
    FavouriteStore(16, "Nova Scotia HobbyCon", "The Annex, 7101 Chebucto Rd, Suite 2A", "Event"),
    FavouriteStore(17, "Sport Card Expo", "Zatzman Sportsplex, 110 Wyse Rd, Dartmouth", "Event")
)

/*

    The whole screen. Shows the list, or the empty message if theres nothing saved.

 */
@Composable
fun FavouritesScreen(
    favourites: List<FavouriteStore>,
    onDelete: (FavouriteStore) -> Unit
) {
    if (favourites.isEmpty()) {
        EmptyFavourites()
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Your Favourites (${favourites.size})",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            // key = id so the right card disappears when one gets deleted
            items(favourites, key = { it.id }) { shop ->
                FavouriteCard(
                    shop = shop,
                    onDelete = { onDelete(shop) }
                )
            }
        }
    }
}

/*

    One saved shop. Category tag on top, then the name and address,
    with the delete button on the right.

 */
@Composable
fun FavouriteCard(
    shop: FavouriteStore,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                CategoryTag(category = shop.category)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = shop.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = shop.address,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onDelete) {
                Icon(
                    painter = painterResource(R.drawable.ic_delete),
                    contentDescription = "Remove ${shop.name} from favourites",
                    tint = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}

/*

    Little rounded tag that says TCG or Sports cards.

 */
@Composable
private fun CategoryTag(category: String) {
    Surface(
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
    ) {
        Text(
            text = category,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

/*

    Shows when nothing is saved yet. Big faded heart with a hint under it.

 */
@Composable
private fun EmptyFavourites() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_favourite),
            contentDescription = null,
            modifier = Modifier.size(72.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "No favourites yet",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Tap the heart on a shop on the map to save it here.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

/*

    Previews so you can see both versions without running the app.

 */
@Preview(showBackground = true)
@Composable
fun FavouritesScreenPreview() {
    HCCMOBIFinalProjectTheme {
        FavouritesScreen(favourites = sampleFavourites, onDelete = {})
    }
}

@Preview(showBackground = true)
@Composable
fun FavouritesEmptyPreview() {
    HCCMOBIFinalProjectTheme {
        FavouritesScreen(favourites = emptyList(), onDelete = {})
    }
}
