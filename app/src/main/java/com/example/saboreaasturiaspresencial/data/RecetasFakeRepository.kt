package com.example.saboreaasturiaspresencial.data

import com.example.saboreaasturiaspresencial.models.RecetaModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class RecetasFakeRepository : RecetasRepository {

    private val _recetas = MutableStateFlow(mockRecetaList)
    override val recetas: StateFlow<List<RecetaModel>> = _recetas.asStateFlow()

    override suspend fun cargarRecetasEspanolas() {
        _recetas.value = mockRecetaList
    }

    override suspend fun getRecetaPorId(id: Int): RecetaModel? {
        return _recetas.value.find { it.id == id }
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
