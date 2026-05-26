package com.example.saboreaasturiaspresencial.presentation.details

import androidx.lifecycle.SavedStateHandle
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
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecetaDetailsViewModel @Inject constructor(
    private val repository: RecetasRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val recetaId: Int = checkNotNull(savedStateHandle.get<Int>("recetaId")) {
        "Falta el argumento recetaId en la navegación"
    }

    private val _detalle = MutableStateFlow<DetailUiState>(DetailUiState.Loading)

    // Combinamos el detalle traído de la API con el estado de favoritas
    // del repositorio para que el corazón se mantenga sincronizado.
    val uiState: StateFlow<DetailUiState> = combine(
        _detalle.asStateFlow(),
        repository.recetas
    ) { detalle, recetas ->
        if (detalle is DetailUiState.Success) {
            val esFav = recetas.find { it.id == recetaId }?.esFavorita
                ?: detalle.receta.esFavorita
            detalle.copy(receta = detalle.receta.copy(esFavorita = esFav))
        } else {
            detalle
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = DetailUiState.Loading
    )

    init {
        cargarReceta()
    }

    fun cargarReceta() {
        viewModelScope.launch {
            _detalle.value = DetailUiState.Loading
            _detalle.value = try {
                val receta = repository.getRecetaPorId(recetaId)
                if (receta == null) DetailUiState.Error("No se encontró la receta")
                else DetailUiState.Success(receta)
            } catch (e: Exception) {
                DetailUiState.Error(e.message ?: "Error al cargar la receta")
            }
        }
    }

    fun onFavoritaClick() {
        repository.toggleFavorita(recetaId)
    }
}


sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(val receta: RecetaModel) : DetailUiState
    data class Error(val message: String) : DetailUiState
}
