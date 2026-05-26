package com.example.saboreaasturiaspresencial.presentation.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.saboreaasturiaspresencial.R
import com.example.saboreaasturiaspresencial.models.RecetaModel
import com.example.saboreaasturiaspresencial.presentation.home.RecetaCard


@Composable
fun FavoritesRoute(
    onRecetaClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: FavoritesViewModel = hiltViewModel()
) {
    val favoritas by viewModel.favoritas.collectAsState()
    FavoritesScreen(
        modifier = modifier,
        favoritas = favoritas,
        onRecetaClick = onRecetaClick,
        onFavoritaClick = { id -> viewModel.onFavoritaClick(id) }
    )
}

@Composable
fun FavoritesScreen(
    favoritas: List<RecetaModel>,
    onRecetaClick: (Int) -> Unit,
    onFavoritaClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    if (favoritas.isEmpty()) {
        EmptyFavoritesContent(modifier = modifier)
    } else {
        LazyVerticalStaggeredGrid(
            columns = StaggeredGridCells.Fixed(2),
            modifier = modifier,
            verticalItemSpacing = 8.dp,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(8.dp)
        ) {
            items(favoritas, key = { it.id }) { receta ->
                RecetaCard(
                    recetaModel = receta,
                    esFavorita = receta.esFavorita,
                    onFavoritaClick = { onFavoritaClick(receta.id) },
                    onRecetaClick = { onRecetaClick(receta.id) }
                )
            }
        }
    }
}

@Composable
private fun EmptyFavoritesContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Outlined.FavoriteBorder,
            contentDescription = null,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        Text(
            text = stringResource(R.string.favoritas_vacio),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
