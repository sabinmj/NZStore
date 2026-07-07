package com.blueb.nzstore.app.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.scene.SinglePaneSceneStrategy
import androidx.navigation3.ui.NavDisplay
import com.blueb.mallunz.navigation.NavKeyWrapper
import com.blueb.mallunz.navigation.destinations.AppDestination
import com.blueb.mallunz.navigation.toNavKeyWrapper

@Composable
actual fun AppNavHost(backstack: SnapshotStateList<NavKeyWrapper>, rootPaddingValues: PaddingValues) {
    val context = androidx.compose.ui.platform.LocalContext.current
    NavDisplay(
        backStack = backstack,
        sceneStrategy = SinglePaneSceneStrategy(),
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        onBack = {
            if (backstack.size > 1) {
                backstack.removeAt(backstack.lastIndex)
            } else {
                (context as? android.app.Activity)?.finish()
            }
        },
        entryProvider = { key ->
            NavEntry(key) {
                SharedNavigationContent(
                    destination = key.navigationDestination,
                    backstack = backstack,
                    rootPaddingValues = rootPaddingValues
                )
            }
        }
    )
}
