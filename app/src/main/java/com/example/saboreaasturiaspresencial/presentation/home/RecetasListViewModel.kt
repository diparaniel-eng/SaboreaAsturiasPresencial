package com.example.saboreaasturiaspresencial.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.saboreaasturiaspresencial.data.RecetasRepository
import com.example.saboreaasturiaspresencial.models.RecetaModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class RecetasListViewModel @Inject constructor(
    private val repository: RecetasRepository
) : ViewModel() {

    private val _loadState = MutableStateFlow<LoadState>(LoadState.Loading)

    val uiState: StateFlow<RecetasUiState> = combine(
        repository.recetas,
        _loadState.asStateFlow()
    ) { recetas, loadState ->
        when (loadState) {
            LoadState.Loading -> RecetasUiState.Loading
            is LoadState.Error -> RecetasUiState.Error(loadState.message)
            LoadState.Ready -> RecetasUiState.Success(recetas)
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = RecetasUiState.Loading
    )

    init {
        loadRecetas()
    }

    fun loadRecetas() {
        viewModelScope.launch {
            _loadState.value = LoadState.Loading
            try {
                // Simular pequeña espera de red
                delay(1500L)
                repository.cargarRecetasEspanolas()
                _loadState.value = LoadState.Ready
            } catch (e: Exception) {
                _loadState.value = LoadState.Error(
                    e.message ?: "Ha ocurrido un error al cargar las recetas"
                )
            }
        }
    }

    fun onFavoritaClick(recetaId: Int) {
        repository.toggleFavorita(recetaId)
    }
}


// Estado interno de carga (separado del estado de UI)
private sealed interface LoadState {
    data object Loading : LoadState
    data object Ready : LoadState
    data class Error(val message: String) : LoadState
}


// UI State para la pantalla de lista
sealed interface RecetasUiState {
    data object Loading : RecetasUiState
    data class Success(val recetaList: List<RecetaModel>) : RecetasUiState
    data class Error(val message: String) : RecetasUiState
}
