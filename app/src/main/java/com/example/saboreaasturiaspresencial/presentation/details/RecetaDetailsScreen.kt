package com.example.saboreaasturiaspresencial.presentation.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil3.compose.AsyncImage
import com.example.saboreaasturiaspresencial.models.RecetaModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecetaDetailsScreen(
    recetaId: Int,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RecetaDetailsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = (uiState as? DetailUiState.Success)?.receta?.nombre
                            ?: "Detalle"
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                actions = {
                    val receta = (uiState as? DetailUiState.Success)?.receta
                    if (receta != null) {
                        IconButton(onClick = { viewModel.onFavoritaClick() }) {
                            Icon(
                                imageVector = if (receta.esFavorita) Icons.Default.Favorite
                                else Icons.Outlined.FavoriteBorder,
                                contentDescription = "Marcar favorita"
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            when (val state = uiState) {
                DetailUiState.Loading -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator()
                        Spacer(Modifier.height(12.dp))
                        Text("Cargando receta…")
                    }
                }

                is DetailUiState.Error -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = state.message)
                        Spacer(Modifier.height(12.dp))
                        Button(onClick = { viewModel.cargarReceta() }) {
                            Text("Reintentar")
                        }
                    }
                }

                is DetailUiState.Success -> {
                    DetailContent(receta = state.receta)
                }
            }
        }
    }
}


@Composable
private fun DetailContent(receta: RecetaModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        AsyncImage(
            model = receta.imagenUrl,
            contentDescription = "Imagen de ${receta.nombre}",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = receta.nombre,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (!receta.area.isNullOrBlank()) {
                    AssistChip(
                        onClick = {},
                        label = { Text(receta.area) },
                        colors = AssistChipDefaults.assistChipColors()
                    )
                }
                if (!receta.categoria.isNullOrBlank()) {
                    AssistChip(
                        onClick = {},
                        label = { Text(receta.categoria) }
                    )
                }
            }

            if (!receta.instrucciones.isNullOrBlank()) {
                Text(
                    text = "Instrucciones",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 8.dp)
                )
                Text(
                    text = receta.instrucciones,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
