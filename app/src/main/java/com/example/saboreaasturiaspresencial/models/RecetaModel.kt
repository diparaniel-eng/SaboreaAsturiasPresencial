package com.example.saboreaasturiaspresencial.models

data class RecetaModel(
    val id: Int,
    val nombre: String,
    val imagenUrl: String,
    val esFavorita: Boolean = false,
    val categoria: String? = null,
    val area: String? = null,
    val instrucciones: String? = null,
    val youtube: String? = null
)
