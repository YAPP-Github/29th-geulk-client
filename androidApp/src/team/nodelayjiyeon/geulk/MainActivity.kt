package team.nodelayjiyeon.geulk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat.enableEdgeToEdge
import geulk.App

public class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    enableEdgeToEdge(window)
    super.onCreate(savedInstanceState)
    setContent { App() }
  }
}