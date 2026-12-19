package com.drdisagree.teledrive.presentation.navigation

import org.jetbrains.compose.resources.StringResource
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.InsertDriveFile
import androidx.compose.material.icons.automirrored.outlined.InsertDriveFile
import androidx.compose.material.icons.filled.CollectionsBookmark
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Photo
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.CollectionsBookmark
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Photo
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.drdisagree.teledrive.resources.Res
import com.drdisagree.teledrive.resources.nav_files
import com.drdisagree.teledrive.resources.nav_gallery
import com.drdisagree.teledrive.resources.nav_home
import com.drdisagree.teledrive.resources.nav_settings
import com.drdisagree.teledrive.resources.photos_nav_search

enum class TopLevelDestination(
    val route: Route,
    val labelRes: StringResource,
    val icon: ImageVector,
    val selectedIcon: ImageVector
) {
    GALLERY(Route.Gallery, Res.string.nav_gallery, Icons.Outlined.Photo, Icons.Filled.Photo),
    SEARCH(Route.Search(), Res.string.photos_nav_search, Icons.Outlined.Search, Icons.Filled.Search),
    HOME(Route.Home, Res.string.nav_home, Icons.Outlined.CollectionsBookmark, Icons.Filled.CollectionsBookmark),
    FILES(
        Route.Files(),
        Res.string.nav_files,
        Icons.AutoMirrored.Outlined.InsertDriveFile,
        Icons.AutoMirrored.Filled.InsertDriveFile
    ),
    SETTINGS(Route.Settings, Res.string.nav_settings, Icons.Outlined.Settings, Icons.Filled.Settings)
}
