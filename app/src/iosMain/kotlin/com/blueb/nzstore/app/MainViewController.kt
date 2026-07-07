package com.blueb.nzstore.app

import androidx.compose.ui.window.ComposeUIViewController
import com.blueb.nzstore.app.ui.App
import platform.UIKit.UIViewController

fun MainViewController(): UIViewController = ComposeUIViewController {
    App()
}
