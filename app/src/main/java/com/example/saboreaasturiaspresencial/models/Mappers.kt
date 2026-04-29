package com.example.saboreaasturiaspresencial.models

import com.example.saboreaasturiaspresencial.data.remote.MealListResponse

fun MealListResponse.toRecetaModelList(): List<RecetaModel> {
    return this.meals?.map { mealBasic ->
        RecetaModel(
            id = mealBasic.id.toInt(),
            nombre = mealBasic.nombre,
            imagenUrl = mealBasic.imagen,
            esFavorita = false
        )
    } ?: emptyList()
}
