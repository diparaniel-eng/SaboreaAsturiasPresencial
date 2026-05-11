package com.example.saboreaasturiaspresencial.data

import com.example.saboreaasturiaspresencial.data.remote.TheMealDbApi
import com.example.saboreaasturiaspresencial.models.RecetaModel
import com.example.saboreaasturiaspresencial.models.toRecetaModelList
import javax.inject.Inject


class RecetasRepositoryImpl @Inject constructor(
    private val theMealDbApi: TheMealDbApi
) : RecetasRepository {

    override suspend fun getRecetasEspanolas(): List<RecetaModel> {
        return theMealDbApi.getRecetasEspanolas().toRecetaModelList()
    }

}


// DATOS FICTICIOS
val mockRecetaList = listOf<RecetaModel>(
    RecetaModel(
        id = 0,
        nombre = "Merluza a la Asturiana",
        imagenUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSaZb_XuvZ2OKKnuvnhnjeEXsYf7w16GDwf1w&s",
        esFavorita = false
    ),
    RecetaModel(
        id = 1,
        nombre = "Ensalada de Verdinas con Verduras",
        imagenUrl = "https://img2.rtve.es/n/1563581",
        esFavorita = false
    ),
    RecetaModel(
        id = 2,
        nombre = "Sopa de Pescado Asturiana",
        imagenUrl = "https://i.blogs.es/1875c6/sopa_pescado/840_560.jpg",
        esFavorita = false
    ),
    RecetaModel(
        id = 3,
        nombre = "Truchas del Nalón al Vapor",
        imagenUrl = "https://okdiario.com/img/2020/04/19/trucha-al-vapor-al-estilo-asiatico-1-655x368.jpg",
        esFavorita = false
    )
)