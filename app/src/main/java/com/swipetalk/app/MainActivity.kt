package com.swipetalk.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.swipetalk.app.ui.SwipeTalkApp
import com.swipetalk.app.ui.theme.SwipeTalkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SwipeTalkTheme {
                SwipeTalkApp()
            }
        }
    }
}
