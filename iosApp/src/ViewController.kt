import androidx.compose.ui.window.ComposeUIViewController
import geulk.App
import platform.UIKit.UIViewController

public fun makeViewController(): UIViewController = ComposeUIViewController { App() }