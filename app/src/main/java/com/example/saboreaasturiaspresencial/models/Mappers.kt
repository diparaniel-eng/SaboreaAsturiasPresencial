package com.example.saboreaasturiaspresencial.models

import com.example.saboreaasturiaspresencial.data.remote.MealDetail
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

fun MealDetail.toRecetaModel(esFavorita: Boolean = false): RecetaModel {
    return RecetaModel(
        id = this.id.toInt(),
        nombre = this.nombre,
        imagenUrl = this.imagen.orEmpty(),
        esFavorita = esFavorita,
        categoria = this.categoria,
        area = this.area,
        instrucciones = this.instrucciones,
        youtube = this.youtube
    )
}
