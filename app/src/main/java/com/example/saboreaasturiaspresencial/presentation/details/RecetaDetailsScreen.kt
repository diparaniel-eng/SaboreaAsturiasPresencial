package com.example.saboreaasturiaspresencial.presentation.details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.modifier.ModifierLocalConsumer


@Composable
fun RecetaDetailsScreen(
    recetaId:Int,
    onBack: () -> Unit
) {
    Box(modifier= Modifier.fillMaxSize()){
        Text(text="Pantalla detalle - $recetaId")
    }
}