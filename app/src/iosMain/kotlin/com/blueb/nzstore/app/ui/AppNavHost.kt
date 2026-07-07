package com.blueb.nzstore.app.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.blueb.mallunz.navigation.NavKeyWrapper
import com.blueb.mallunz.navigation.destinations.AppDestination
import com.blueb.mallunz.navigation.toNavKeyWrapper

@Composable
actual fun AppNavHost(backstack: SnapshotStateList<NavKeyWrapper>, rootPaddingValues: PaddingValues) {
    var previousStackSize by remember { mutableIntStateOf(backstack.size) }
    val isPush = backstack.size >= previousStackSize
    previousStackSize = backstack.size

    val currentEntry = backstack.lastOrNull()
    val saveableStateHolder = rememberSaveableStateHolder()

    if (currentEntry != null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    awaitPointerEventScope {
                        while (true) {
                            val down = awaitFirstDown(requireUnconsumed = false)
                            val edge = 24.dp.toPx()

                            if (down.position.x <= edge) {
                                var drag: PointerInputChange?
                                do {
                                    val event = awaitPointerEvent()
                                    drag = event.changes.firstOrNull()
                                    if (drag != null && drag.position.x - down.position.x > 50.dp.toPx()) {
                                        if (backstack.size > 1) {
                                            backstack.removeAt(backstack.lastIndex)
                                            drag.consume()
                                            while (drag != null && drag.pressed) {
                                                 val e = awaitPointerEvent()
                                                 drag = e.changes.firstOrNull()
                                                 drag?.consume()
                                            }
                                        }
                                        break
                                    }
                                } while (drag != null && drag.pressed)
                            }
                        }
                    }
                }
        ) {
            AnimatedContent(
                targetState = currentEntry,
                transitionSpec = {
                    if (isPush) {
                        (slideInHorizontally(animationSpec = tween(300)) { width -> width } + fadeIn(animationSpec = tween(300))).togetherWith(
                            slideOutHorizontally(animationSpec = tween(300)) { width -> -width / 3 } + fadeOut(animationSpec = tween(300))
                        )
                    } else {
                        (slideInHorizontally(animationSpec = tween(300)) { width -> -width / 3 } + fadeIn(animationSpec = tween(300))).togetherWith(
                            slideOutHorizontally(animationSpec = tween(300)) { width -> width } + fadeOut(animationSpec = tween(300))
                        )
                    }
                },
                label = "iOS_Navigation_Transition"
            ) { targetEntry ->
                saveableStateHolder.SaveableStateProvider(targetEntry.hashCode()) {
                    SharedNavigationContent(
                        destination = targetEntry.navigationDestination,
                        backstack = backstack,
                        rootPaddingValues = rootPaddingValues
                    )
                }
            }
        }
    } else {
        Text("No screen to display")
    }
}
