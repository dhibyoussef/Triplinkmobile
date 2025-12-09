package com.triplink.app.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.triplink.app.data.model.Destination

@Composable
fun DestinationCard(
    destination: Destination,
    onCardClick: () -> Unit,
    onWishlistClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        onClick = onCardClick
    ) {
        Column {
            // Destination image, name, etc.
            Text(
                text = destination.name,
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            // Wishlist button
            IconButton(onClick = onWishlistClick) {
                Icon(
                    imageVector = if (destination.wishlisted) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Wishlist",
                    tint = if (destination.wishlisted) Color.Red else MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
