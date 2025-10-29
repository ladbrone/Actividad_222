package com.example.actividad222

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import com.example.actividad222.ui.screens.*
import com.example.actividad222.ui.theme.Actividad222Theme
import com.example.actividad222.ui.utils.rememberWindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Actividad222Theme {
                val windowSize = rememberWindowSizeClass()

                when (windowSize.widthSizeClass) {
                    WindowWidthSizeClass.Compact -> SmallScreen()
                    WindowWidthSizeClass.Medium -> MediumScreen()
                    WindowWidthSizeClass.Expanded -> ExpandedScreen()
                    else -> SmallScreen()
                }
            }
        }
    }
}
