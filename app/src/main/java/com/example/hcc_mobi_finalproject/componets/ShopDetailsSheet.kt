package com.example.hcc_mobi_finalproject.componets

/*
    section 2. marker info (jason)
    bottom sheet pops up when a shop is tapped.

    (jason again) no more mock data except preview - shop details come from database
*/

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.hcc_mobi_finalproject.data.entity.Shop
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import com.example.hcc_mobi_finalproject.R
import com.example.hcc_mobi_finalproject.ui.theme.HCCMOBIFinalProjectTheme
import androidx.compose.ui.text.font.FontWeight
import com.example.hcc_mobi_finalproject.data.CATEGORY_TCG

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopDetailsSheet(
    // Local Properties to be used by the sheet
    shop: Shop,
    isFavourite: Boolean,
    onToggleFavourite: () -> Unit,
    onDismiss: () -> Unit) {

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        // Set current details to global details
        ShopDetailsContent(
            shop = shop,
            isFavourite = isFavourite,
            onToggleFavourite = onToggleFavourite
        )
    }
}

// inside of sheet
@Composable
fun ShopDetailsContent(
    shop: Shop,
    isFavourite: Boolean,
    onToggleFavourite: () -> Unit,
    modifier: Modifier = Modifier,
    ) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .padding(bottom = 32.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ){
            ShopCategoryTag(category = shop.category);

            //Calling FavoriteButton method to update on click and display depending on local property
            FavouriteButton(
                isFavourite = isFavourite,
                onClick = onToggleFavourite
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = shop.name,
            style = MaterialTheme.typography.headlineSmall,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                painter = painterResource(R.drawable.ic_map),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = shop.address,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))

        Text(
            text = "About",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = shop.description,
            style = MaterialTheme.typography.bodyMedium
        )

        // section 3, favourite button goes here
    }
}

// heart button: filled when saved, outline when not
@Composable
private fun FavouriteButton(isFavourite: Boolean, onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(
            painter = painterResource(
                if (isFavourite) R.drawable.ic_heart_minus
                else R.drawable.ic_heart_plus
            ),
            contentDescription = if (isFavourite) "Remove from favourites"
            else "Add to favourites",
            tint = if (isFavourite) MaterialTheme.colorScheme.error
            else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
// rounded TCG / SPORTS tag at top of sheet
@Composable
private fun ShopCategoryTag(category: String) {
    Surface(
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.secondaryContainer
    ) {
        Text(
            text = category,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

// (jason) sample shop for previews below - not real data
private val previewShop = Shop(
    id = 0,
    name = "Preview Card Shop",
    address = "123 Example St, Halifax, NS",
    category = CATEGORY_TCG,
    description = "A fake card shop that doesn't exist.",
    latitude = 44.6488,
    longitude = -63.5752,
)

@Preview(showBackground = true)
@Composable
fun ShopDetailsContentPreview() {
    HCCMOBIFinalProjectTheme {
        ShopDetailsContent(shop = previewShop, isFavourite = false, onToggleFavourite = {})
    }
}

@Preview(showBackground = true, name = "Favourited")
@Composable
fun ShopDetailsContentFavouritedPreview() {
    HCCMOBIFinalProjectTheme {
        ShopDetailsContent(
            shop = previewShop,
            isFavourite = true,
            onToggleFavourite = {})
    }
}