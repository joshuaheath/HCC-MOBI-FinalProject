package com.example.hcc_mobi_finalproject.componets

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkOut
import androidx.compose.foundation.Image
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.hcc_mobi_finalproject.R

// Source - https://stackoverflow.com/a/76594501
// Posted by David Aleksanyan, modified by community. See post 'Timeline' for change history
// Retrieved 2026-12-10, License - CC BY-SA 4.0

@Composable
fun FilterCheckbox(
    modifier: Modifier = Modifier,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    @DrawableRes iconId: Int
) {
    IconButton(modifier = modifier, onClick = { onCheckedChange(!checked) }) {
        //the box image frame unchecked
        Image(
            painter = painterResource(id = R.drawable.ic_map), //TODO: Replace this with a more appropriate asset
            contentDescription = "Unchecked"
        )
        AnimatedVisibility(
            modifier = modifier,
            visible = checked,
            exit = shrinkOut(shrinkTowards = Alignment.TopStart) + fadeOut()
        ) {
            //the check only (without the surrounding box)
            Image(
                painter = painterResource(id = iconId), //TODO: Make TCG asset fit crop better
                contentDescription = "Checked"
            )
        }
    }
}
