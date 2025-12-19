package com.example.cleancodemvi.presentation.search

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.cleancodemvi.presentation.search.viewmodel.ImageViewModel

@Composable
fun SearchScreen(viewModel: ImageViewModel, uiState: SearchState) {

    Column {
        TextField(
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search query...") },
            value = uiState.query,
            onValueChange = { query ->
                viewModel.onAction(SearchIntent.EnterSearchQuery(query = query))
            },
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )
        ItemImage(uiState)
    }
}

@Composable
fun ItemImage(uiState: SearchState) {
    if (uiState.isLoading) {
        Box(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .padding(10.dp)
                .fillMaxSize()
        ) {
            items(uiState.datas) {
                AsyncImage(
                    model = it.imageUrl,
                    modifier = Modifier
                        .padding(12.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .fillMaxWidth()
                        .height(300.dp),
                    contentDescription = null,
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}