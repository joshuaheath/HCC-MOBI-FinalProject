package com.example.hcc_mobi_finalproject.componets

/*
    section 2. marker info (jason)
    bottom sheet pops up when a shop is tapped.
    mock data for now; will pull from database
*/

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopDetailsSheet(shop: Shop, onDismiss: () -> Unit) {

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        ShopDetailsContent(shop = shop)
    }
}

// inside of sheet
@Composable
fun ShopDetailsContent(shop: Shop, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth().padding(24.dp)) {
        Text(text = shop.name)
        Text(text = shop.address)
        Text(text = shop.description)
    }
}