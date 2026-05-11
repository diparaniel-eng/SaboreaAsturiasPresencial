package com.example.saboreaasturiaspresencial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.saboreaasturiaspresencial.navigation.AppNavigation
import com.example.saboreaasturiaspresencial.ui.theme.SaboreaAsturiasPresencialTheme
import dagger.hilt.android.AndroidEntryPoint



@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SaboreaAsturiasPresencialTheme {
                AppNavigation()
            }
        }
    }



}


