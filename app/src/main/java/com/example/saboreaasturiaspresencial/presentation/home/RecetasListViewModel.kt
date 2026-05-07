package com.example.saboreaasturiaspresencial.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.saboreaasturiaspresencial.data.RecetasRepositoryImpl
import com.example.saboreaasturiaspresencial.data.remote.RetrofitClient
import com.example.saboreaasturiaspresencial.models.RecetaModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RecetasListViewModel (
    private val repository: RecetasRepositoryImpl
) : ViewModel() {
    private val _uiState = MutableStateFlow<RecetasUiState>(RecetasUiState.Loading)
    val uiState: StateFlow<RecetasUiState> = _uiState.asStateFlow()

    init{
        loadRecetas()
    }


    fun loadRecetas(){
        viewModelScope.launch{
            _uiState.value = RecetasUiState.Loading
            _uiState.value=try{
                // simular que me conecto a una Bd para traer recetas
                delay(2000L)

                val recetas:List<RecetaModel> = repository.getRecetasEspanolas()
                RecetasUiState.Success(recetas)
            }catch(e: Exception) {
                RecetasUiState.Error(
                    e.message ?: "Ha ocurrido un error al cargar las recetas"
                )
            }
        }
    }



    fun onFavoritaClicK(
        recetaId:Int
    ){
        _uiState.update { currentState ->
            if(currentState is RecetasUiState.Success){
                currentState.copy(
                    recetaList = currentState.recetaList.map{ receta ->
                        if(receta.id == recetaId){
                            receta.copy(esFavorita= !receta.esFavorita)
                        }else{
                            receta
                        }

                    }
                )
            }else{
                currentState
            }

        }
    }


    // FACTORÍA para crear un ViewModel con un parámetro de tipo Repositorio
    companion object{
        var factory : ViewModelProvider.Factory= viewModelFactory {
            initializer {
                RecetasListViewModel(RecetasRepositoryImpl(RetrofitClient().recetaApi))
            }
        }
    }



}





// UI State
sealed interface RecetasUiState {
    data object Loading : RecetasUiState
    data class Success(val recetaList: List<RecetaModel>) : RecetasUiState
    data class Error(val message: String) : RecetasUiState
}


