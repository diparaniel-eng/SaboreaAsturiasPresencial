package com.example.saboreaasturiaspresencial.data

import com.example.saboreaasturiaspresencial.models.RecetaModel

interface RecetasRepository {
    suspend fun getRecetasEspanolas(): List<RecetaModel>
}