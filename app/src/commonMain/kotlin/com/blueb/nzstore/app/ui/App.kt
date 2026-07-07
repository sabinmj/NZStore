package com.blueb.nzstore.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.blueb.mallunz.common_compose_ui.theme.MalluNzTheme
import com.blueb.mallunz.navigation.NavKeyWrapper
import com.blueb.mallunz.navigation.destinations.AppDestination
import com.blueb.mallunz.navigation.rememberBackstack
import com.blueb.mallunz.navigation.toNavKeyWrapper

@Composable
fun App() {
    MalluNzTheme {
        val backstack = rememberBackstack<NavKeyWrapper>()
        LaunchedEffect(backstack) {
            if (backstack.isEmpty()) {
                backstack.add(AppDestination.Home.toNavKeyWrapper())
            }
        }

        val snackbarHostState = remember { SnackbarHostState() }

        Scaffold(
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MalluNzTheme.colors.background)
            ) {
                if (backstack.isNotEmpty()) {
                    AppNavHost(backstack = backstack, rootPaddingValues = paddingValues)
                }
            }
        }
    }
}
