package com.example.saboreaasturiaspresencial.recetaslist

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.saboreaasturiaspresencial.data.mockRecetaList
import com.example.saboreaasturiaspresencial.models.RecetaModel

@Composable
fun RecetaCard (modifier: Modifier = Modifier, recetaModel: RecetaModel,
                esFavorita:Boolean,
                onFavoritaClick:()->Unit){
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ){

        Box(modifier=Modifier.fillMaxSize()){
            //imagen
            AsyncImage(
                model=recetaModel.imagenUrl,
                contentDescription = "Imagen de la receta",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            )
            // icono
            Icon(
                imageVector = if(esFavorita) Icons.Default.Favorite else Icons.Outlined.FavoriteBorder,
                contentDescription = "Icono favorito",
                modifier= Modifier
                    .size(40.dp)
                    .padding(8.dp)
                    .align(Alignment.TopEnd)
                    .clickable{
                        onFavoritaClick()
                    }
            )
        }
    }

}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RecetaCardPreview(){
    RecetaCard(recetaModel=mockRecetaList.first(),
        esFavorita=false,
        onFavoritaClick = {})
}
