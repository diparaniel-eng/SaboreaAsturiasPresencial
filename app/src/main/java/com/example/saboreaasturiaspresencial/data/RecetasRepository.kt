package com.example.saboreaasturiaspresencial.data

import com.example.saboreaasturiaspresencial.models.RecetaModel
import kotlinx.coroutines.flow.StateFlow

interface RecetasRepository {

    /**
     * Lista cacheada de recetas con el estado de favoritas aplicado.
     * Las pantallas (Home, Favoritos, Plan Semanal) la observan.
     */
    val recetas: StateFlow<List<RecetaModel>>

    /**
     * Descarga las recetas españolas y rellena la caché.
     * Preserva las favoritas marcadas si se vuelve a llamar.
     */
    suspend fun cargarRecetasEspanolas()

    /**
     * Obtiene el detalle completo de una receta desde la API.
     * Devuelve null si no se encuentra.
     */
    suspend fun getRecetaPorId(id: Int): RecetaModel?

    /**
     * Cambia el estado de favorita de una receta.
     */
    fun toggleFavorita(id: Int)
}
