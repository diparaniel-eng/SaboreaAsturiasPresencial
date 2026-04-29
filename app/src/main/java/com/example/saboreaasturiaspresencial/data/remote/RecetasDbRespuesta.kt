package com.example.saboreaasturiaspresencial.data.remote

import com.squareup.moshi.Json

// DTO para listados
data class MealListResponse(
    val meals: List<MealBasic>?
)


data class MealBasic(
    @Json(name = "idMeal")
    val id: String,

    @Json(name = "strMeal")
    val nombre: String,

    @Json(name = "strMealThumb")
    val imagen: String
)


// DTO para consultas y búsquedas
data class MealSearchResponse(
    val meals: List<MealDetail>?
)

data class MealDetail(
    @Json(name = "idMeal")
    val id: String,

    @Json(name = "strMeal")
    val nombre: String,

    @Json(name = "strCategory")
    val categoria: String?,

    @Json(name = "strArea")
    val area: String?,

    @Json(name = "strInstructions")
    val instrucciones: String?,

    @Json(name = "strMealThumb")
    val imagen: String?,

    @Json(name = "strYoutube")
    val youtube: String?
)

