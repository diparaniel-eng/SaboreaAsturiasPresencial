package com.example.saboreaasturiaspresencial.data

import com.example.saboreaasturiaspresencial.data.remote.TheMealDbApi
import com.example.saboreaasturiaspresencial.models.RecetaModel
import com.example.saboreaasturiaspresencial.models.toRecetaModel
import com.example.saboreaasturiaspresencial.models.toRecetaModelList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class RecetasRepositoryImpl @Inject constructor(
    private val theMealDbApi: TheMealDbApi
) : RecetasRepository {

    private val _recetas = MutableStateFlow<List<RecetaModel>>(emptyList())
    override val recetas: StateFlow<List<RecetaModel>> = _recetas.asStateFlow()

    override suspend fun cargarRecetasEspanolas() {
        val nuevas = theMealDbApi.getRecetasEspanolas().toRecetaModelList()
        // Conservar los ids ya marcados como favoritos
        val favoritasIds = _recetas.value.filter { it.esFavorita }.map { it.id }.toSet()
        _recetas.value = nuevas.map { receta ->
            if (receta.id in favoritasIds) receta.copy(esFavorita = true) else receta
        }
    }

    override suspend fun getRecetaPorId(id: Int): RecetaModel? {
        val respuesta = theMealDbApi.getRecetaPorId(id.toString())
        val detalle = respuesta.meals?.firstOrNull() ?: return null
        val esFavorita = _recetas.value.find { it.id == id }?.esFavorita ?: false
        return detalle.toRecetaModel(esFavorita = esFavorita)
    }

    override fun toggleFavorita(id: Int) {
        _recetas.update { lista ->
            lista.map { receta ->
                if (receta.id == id) receta.copy(esFavorita = !receta.esFavorita)
                else receta
            }
        }
    }
}


// DATOS FICTICIOS (para previews y tests)
val mockRecetaList = listOf(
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
