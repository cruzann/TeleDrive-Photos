package com.drdisagree.teledrive.presentation.gallery.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Text
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import org.jetbrains.compose.resources.stringResource
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.drdisagree.teledrive.presentation.components.glass.GlassToolbarItem
import com.drdisagree.teledrive.presentation.components.glass.LocalGlassBackdrop
import com.drdisagree.teledrive.presentation.gallery.GalleryTab
import com.drdisagree.teledrive.presentation.platform.LocalPlatformCapabilities

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun GalleryTabSelector(
    selected: GalleryTab,
    onSelect: (GalleryTab) -> Unit
) {
    val backdrop = LocalGlassBackdrop.current
    val compact = LocalPlatformCapabilities.current.usesPointerSelection
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        if (backdrop != null) {
            GlassToolbarItem(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp)
            ) {
                TabButtons(selected, onSelect, backdrop, compact)
            }
        } else if (compact) {
            Box(
                modifier = Modifier
                    .padding(horizontal = 12.dp, vertical = 8.dp)
                    .background(MaterialTheme.colorScheme.surfaceContainer, CircleShape)
                    .padding(horizontal = 6.dp, vertical = 4.dp)
            ) {
                TabButtons(selected, onSelect, null, compact)
            }
        } else {
            Row(Modifier.fillMaxWidth()) {
                GalleryTab.entries.forEach { tab ->
                    val active = tab == selected
                    Column(
                        modifier = Modifier.weight(1f)
                            .selectable(selected = active, role = Role.Tab, onClick = { onSelect(tab) }),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = stringResource(tab.labelRes),
                            color = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 13.dp)
                        )
                        Box(Modifier.fillMaxWidth().height(2.dp).background(
                            if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface
                        ))
                    }
                }
            }
        }
    }
}
