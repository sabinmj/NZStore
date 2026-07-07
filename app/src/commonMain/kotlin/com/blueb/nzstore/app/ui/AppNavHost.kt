package com.blueb.nzstore.app.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import com.blueb.mallunz.navigation.NavKeyWrapper
import com.blueb.mallunz.navigation.destinations.AppDestination
import com.blueb.nzstore.feature.home.HomeScreenNavigation

@Composable
expect fun AppNavHost(
    backstack: SnapshotStateList<NavKeyWrapper>,
    rootPaddingValues: PaddingValues = PaddingValues()
)

@Composable
fun SharedNavigationContent(
    destination: Any?,
    backstack: SnapshotStateList<NavKeyWrapper>,
    rootPaddingValues: PaddingValues = PaddingValues()
) {
    when (destination) {
        is AppDestination.Home -> {
            HomeScreenNavigation(
                rootPaddingValues = rootPaddingValues,
                onNavigate = { }
            )
        }
    }
}
