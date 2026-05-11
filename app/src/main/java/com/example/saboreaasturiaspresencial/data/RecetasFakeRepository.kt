package com.example.saboreaasturiaspresencial.data

import com.example.saboreaasturiaspresencial.models.RecetaModel

class RecetasFakeRepository : RecetasRepository {
    override suspend fun getRecetasEspanolas(): List<RecetaModel> {
        TODO("Not yet implemented")
    }
}