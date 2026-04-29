package com.example.saboreaasturiaspresencial.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface TheMealDbApi {
    @GET("filter.php")
    suspend fun getRecetasEspanolas(
        @Query("a") area: String = "Spanish"
    ): MealListResponse

    @GET("lookup.php")
    suspend fun getRecetaPorId(
        @Query("i") id: String
    ): MealSearchResponse

    @GET("search.php")
    suspend fun buscarRecetasPorNombre(
        @Query("s") nombre: String
    ): MealSearchResponse
}