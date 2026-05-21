package com.example.myapplication.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun EmptyStateView(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    // Gentle floating animation for the icon
    val infiniteTransition = rememberInfiniteTransition(label = "emptyState")
    val offsetY by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = -8f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = EaseInOutCubic),
            repeatMode = RepeatMode.Reverse
        ),
        label = "float"
    )
    val iconAlpha by infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 0.7f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = EaseInOutCubic),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier
                .size(80.dp)
                .graphicsLayer { translationY = offsetY }
                .alpha(iconAlpha),
            tint = MaterialTheme.colorScheme.primary
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.widthIn(max = 280.dp)
        )
    }
}

@Composable
fun EmptyListState(
    modifier: Modifier = Modifier
) {
    EmptyStateView(
        icon = Icons.AutoMirrored.Outlined.List,
        title = "No Lists Yet",
        subtitle = "Create your first list to start organizing your apps",
        modifier = modifier
    )
}

@Composable
fun EmptyCollectionState(
    modifier: Modifier = Modifier
) {
    EmptyStateView(
        icon = Icons.Outlined.Folder,
        title = "No Collections Yet",
        subtitle = "Create a collection to group related lists together",
        modifier = modifier
    )
}

@Composable
fun EmptyAppsInListState(
    modifier: Modifier = Modifier
) {
    EmptyStateView(
        icon = Icons.Default.Inbox,
        title = "No Apps in This List",
        subtitle = "Add apps from the main Apps tab to get started",
        modifier = modifier
    )
}

@Composable
fun NoSearchResultsState(
    query: String,
    modifier: Modifier = Modifier
) {
    EmptyStateView(
        icon = Icons.Default.SearchOff,
        title = "No Results Found",
        subtitle = "No matches for \"$query\". Try a different search term.",
        modifier = modifier
    )
}

@Composable
fun EmptyFilterResultsState(
    filterName: String,
    modifier: Modifier = Modifier
) {
    EmptyStateView(
        icon = Icons.Default.Inbox,
        title = "No $filterName Apps",
        subtitle = "There are no apps matching the current filter",
        modifier = modifier
    )
}

private val EaseInOutCubic = CubicBezierEasing(0.65f, 0f, 0.35f, 1f)
