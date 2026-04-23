package com.example.saboreaasturiaspresencial.recetaslist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.saboreaasturiaspresencial.R
import com.example.saboreaasturiaspresencial.models.RecetaModel


@Composable
fun RecetasListScreen(
    modifier: Modifier = Modifier,
    uiState: RecetasUiState,
    onFavoritaClick: (Int) -> Unit,
    onRetryClick: () -> Unit
) {

    when ( uiState) {
        RecetasUiState.Loading -> {
            LoadingContent(modifier=modifier)
        }

        is RecetasUiState.Success -> {
            RecetasListContent(
                modifier=modifier,
                recetas=uiState.recetaList,
                onFavoritaClick = onFavoritaClick
            )
        }

        is RecetasUiState.Error -> {
          ErrorContent(
              modifier=modifier,
              message=uiState.message,
              onRetryClick = onRetryClick
          )
        }
    }
}


@Composable
fun LoadingContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator(
            strokeWidth = 3.dp,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(text = stringResource(R.string.cargando_recetas))
    }

}


@Composable
fun RecetasListContent(
    modifier: Modifier = Modifier,
    recetas: List<RecetaModel>,
    onFavoritaClick:(Int)->Unit
){
    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Fixed(2),
        modifier = modifier,
        verticalItemSpacing = 8.dp,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(8.dp)

    ) {

        items(recetas) { receta ->

            RecetaCard(
                recetaModel = receta,
                esFavorita = receta.esFavorita,
                onFavoritaClick = {
                    onFavoritaClick(receta.id)
                })

        }

    }
}


@Composable
fun ErrorContent(
    modifier: Modifier = Modifier,
    message: String,
    onRetryClick: () -> Unit
){
    Column(
        modifier=modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text=message)
        Spacer(modifier=Modifier.height(12.dp))
        Button(onClick=onRetryClick){
            Text(text="Reintentar")
        }
    }
}


@Composable
fun RecetasListRoute(
    modifier: Modifier = Modifier,
    viewModel: RecetasListViewModel = viewModel(
        factory = RecetasListViewModel.factory
    )

){
    val uiState by viewModel.uiState.collectAsState()
    RecetasListScreen(
        modifier=modifier,
        uiState = uiState,
        onFavoritaClick = {recetaId -> viewModel.onFavoritaClicK(recetaId)},
        onRetryClick = {
            viewModel.loadRecetas()
        }


    )
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RecetasListScreenPreview() {
    RecetasListRoute(modifier=Modifier.padding(16.dp))
}
