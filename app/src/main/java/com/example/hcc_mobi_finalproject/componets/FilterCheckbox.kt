package com.example.hcc_mobi_finalproject.componets

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.IconButtonDefaults.iconToggleButtonColors
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.IconToggleButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.hcc_mobi_finalproject.R
@Composable
fun FilterCheckbox(
    modifier: Modifier = Modifier,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    @DrawableRes iconId: Int
) {
    val imgScale = 65.dp
    val iconInnerPadding = 8.dp

    IconToggleButton(
        checked = checked,
        onCheckedChange = onCheckedChange,
        colors = iconToggleButtonColors(
            containerColor = MaterialTheme.colorScheme.background,
            contentColor = MaterialTheme.colorScheme.outlineVariant,
            checkedContainerColor = MaterialTheme.colorScheme.background,
            checkedContentColor = MaterialTheme.colorScheme.primary,
        ),
        modifier = modifier
            .size(imgScale)
            .padding(5.dp)
    ) {
        if (checked) {
            Icon(
                painter = painterResource(iconId),
                contentDescription = "Checked",
                modifier = Modifier.padding(iconInnerPadding))
        } else {
            Icon(
                painter = painterResource(iconId),
                contentDescription = "Unchecked",
                modifier = Modifier.padding(iconInnerPadding))
        }
    }

}
