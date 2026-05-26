package com.example.saboreaasturiaspresencial.presentation.today

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil3.compose.AsyncImage


@Composable
fun TodayRoute(
    onRecetaClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TodayViewModel = hiltViewModel()
) {
    val plan by viewModel.planSemanal.collectAsState()
    TodayScreen(
        modifier = modifier,
        plan = plan,
        onRecetaClick = onRecetaClick,
        onFavoritaClick = { id -> viewModel.onFavoritaClick(id) },
        onRegenerarClick = { viewModel.regenerarPlan() }
    )
}


@Composable
fun TodayScreen(
    plan: List<DiaPlan>,
    onRecetaClick: (Int) -> Unit,
    onFavoritaClick: (Int) -> Unit,
    onRegenerarClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val hayRecetas = plan.any { it.receta != null }

    if (!hayRecetas) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Aún no hay recetas cargadas para planificar la semana.",
                style = MaterialTheme.typography.bodyLarge
            )
        }
        return
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Plan semanal",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )
                Button(onClick = onRegenerarClick) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Regenerar")
                }
            }
        }

        items(plan, key = { it.diaNombre }) { diaPlan ->
            DiaPlanRow(
                diaPlan = diaPlan,
                onRecetaClick = onRecetaClick,
                onFavoritaClick = onFavoritaClick
            )
        }
    }
}


@Composable
private fun DiaPlanRow(
    diaPlan: DiaPlan,
    onRecetaClick: (Int) -> Unit,
    onFavoritaClick: (Int) -> Unit
) {
    val receta = diaPlan.receta
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (receta != null) Modifier.clickable { onRecetaClick(receta.id) }
                else Modifier
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.width(82.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = diaPlan.diaNombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Box(
                modifier = Modifier
                    .size(width = 90.dp, height = 70.dp)
                    .clip(RoundedCornerShape(10.dp))
            ) {
                if (receta != null) {
                    AsyncImage(
                        model = receta.imagenUrl,
                        contentDescription = "Imagen de ${receta.nombre}",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = receta?.nombre ?: "Sin asignar",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    maxLines = 2
                )
            }

            if (receta != null) {
                Icon(
                    imageVector = if (receta.esFavorita) Icons.Default.Favorite
                    else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Favorita",
                    modifier = Modifier
                        .size(28.dp)
                        .clickable { onFavoritaClick(receta.id) }
                )
            }
        }
    }
}
