package com.example.saboreaasturiaspresencial.models

data class RecetaModel(
    val id:Int,
    val nombre: String,
    val imagenUrl: String,
    val esFavorita: Boolean=false
)
