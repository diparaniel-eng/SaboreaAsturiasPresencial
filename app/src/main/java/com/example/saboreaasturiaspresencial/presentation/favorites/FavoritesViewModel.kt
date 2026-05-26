package com.example.saboreaasturiaspresencial.presentation.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.saboreaasturiaspresencial.data.RecetasRepository
import com.example.saboreaasturiaspresencial.models.RecetaModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val repository: RecetasRepository
) : ViewModel() {

    val favoritas: StateFlow<List<RecetaModel>> = repository.recetas
        .map { lista -> lista.filter { it.esFavorita } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = emptyList()
        )

    fun onFavoritaClick(recetaId: Int) {
        repository.toggleFavorita(recetaId)
    }
}
