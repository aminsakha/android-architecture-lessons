package com.example.myapplication.feature.artist.presentation.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myapplication.feature.artist.domain.model.Artist
import kotlinx.coroutines.flow.collect

@Composable
fun ArtistSearchScreen(
    viewModel: ArtistSearchViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(viewModel) {
        viewModel.sideEffect.collect { _ -> Unit }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Find an artist", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(
            value = uiState.query,
            onValueChange = { query ->
                viewModel.onAction(ArtistContract.UiAction.QueryChanged(query))
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Artist name") },
            singleLine = true
        )
        Button(
            onClick = { viewModel.onAction(ArtistContract.UiAction.Search) },
            enabled = !uiState.isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Search artists")
        }

        when {
            uiState.isLoading -> CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally))
            uiState.errorMessage != null -> Text(
                text = uiState.errorMessage.orEmpty(),
                color = MaterialTheme.colorScheme.error
            )
            uiState.hasSearched && uiState.artists.isEmpty() -> Text("No artists found.")
            else -> LazyColumn(
                contentPadding = PaddingValues(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(uiState.artists, key = { it.id }) { artist -> ArtistCard(artist) }
            }
        }
    }
}

@Composable
private fun ArtistCard(artist: Artist) {
    Card(Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(artist.name, style = MaterialTheme.typography.titleLarge)
            if (artist.genre.isNotBlank()) Text(artist.genre)
            if (artist.country.isNotBlank()) Text(artist.country)
            if (artist.biography.isNotBlank()) {
                Text(artist.biography, maxLines = 5)
            }
        }
    }
}
