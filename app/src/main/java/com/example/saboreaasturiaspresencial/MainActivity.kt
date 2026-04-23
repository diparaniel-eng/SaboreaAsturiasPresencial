package com.example.saboreaasturiaspresencial

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.saboreaasturiaspresencial.recetaslist.RecetasListRoute
import com.example.saboreaasturiaspresencial.recetaslist.RecetasListScreen
import com.example.saboreaasturiaspresencial.ui.theme.SaboreaAsturiasPresencialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SaboreaAsturiasPresencialTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RecetasListRoute(modifier = Modifier.padding(innerPadding))
                    Log.d("MiApli","ON CREATE")
                }
            }
        }
    }



}


