package com.universitaskuningan.lelaschips

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.universitaskuningan.lelaschips.ui.navigation.LelasAppNavigation
import com.universitaskuningan.lelaschips.ui.theme.LelasChipsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LelasChipsTheme {
                LelasAppNavigation()
            }
        }
    }
}