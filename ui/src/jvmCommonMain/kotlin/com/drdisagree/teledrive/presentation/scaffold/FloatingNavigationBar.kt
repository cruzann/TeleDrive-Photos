package com.drdisagree.teledrive.presentation.scaffold

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.drdisagree.teledrive.presentation.navigation.TopLevelDestination
import org.jetbrains.compose.resources.stringResource

/** Flat, full-width photo-app navigation. All destinations retain their own saved state. */
@Composable
internal fun FloatingNavigationBar(
    selectedIndex: Int,
    onNavigate: (TopLevelDestination) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface,
            tonalElevation = 0.dp
        ) {
            TopLevelDestination.entries.forEachIndexed { index, destination ->
                val selected = index == selectedIndex
                NavigationBarItem(
                    selected = selected,
                    onClick = { if (!selected) onNavigate(destination) },
                    icon = {
                        Icon(if (selected) destination.selectedIcon else destination.icon,
                            contentDescription = null)
                    },
                    label = {
                        Text(stringResource(destination.labelRes), maxLines = 1,
                            overflow = TextOverflow.Ellipsis)
                    },
                    alwaysShowLabel = true
                )
            }
        }
    }
}
