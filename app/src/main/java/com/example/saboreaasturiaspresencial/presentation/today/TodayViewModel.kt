package com.example.saboreaasturiaspresencial.presentation.today

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.saboreaasturiaspresencial.data.RecetasRepository
import com.example.saboreaasturiaspresencial.models.RecetaModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject
import kotlin.random.Random

@HiltViewModel
class TodayViewModel @Inject constructor(
    private val repository: RecetasRepository
) : ViewModel() {

    // Semilla para mezclar las recetas. Cambiándola se regenera el plan.
    private val _semilla = MutableStateFlow(System.currentTimeMillis())

    val planSemanal: StateFlow<List<DiaPlan>> = combine(
        repository.recetas,
        _semilla.asStateFlow()
    ) { recetas, semilla ->
        construirPlan(recetas, semilla)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = construirPlan(emptyList(), 0L)
    )

    fun regenerarPlan() {
        _semilla.value = System.currentTimeMillis()
    }

    fun onFavoritaClick(recetaId: Int) {
        repository.toggleFavorita(recetaId)
    }

    private fun construirPlan(recetas: List<RecetaModel>, semilla: Long): List<DiaPlan> {
        val mezcladas = if (recetas.isEmpty()) emptyList()
        else recetas.shuffled(Random(semilla))

        return DIAS.mapIndexed { index, dia ->
            val receta = if (mezcladas.isEmpty()) null
            else mezcladas[index % mezcladas.size]
            DiaPlan(diaNombre = dia, receta = receta)
        }
    }

    companion object {
        private val DIAS = listOf(
            "Lunes", "Martes", "Miércoles", "Jueves",
            "Viernes", "Sábado", "Domingo"
        )
    }
}

data class DiaPlan(
    val diaNombre: String,
    val receta: RecetaModel?
)
