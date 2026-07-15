package com.example.myapplication.feature.track.presentation.search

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
import com.example.myapplication.feature.track.domain.model.Track
import kotlinx.coroutines.flow.collect

@Composable
fun TrackSearchScreen(
    viewModel: TrackSearchViewModel,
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
        Text("Find a track", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(
            value = uiState.artistQuery,
            onValueChange = { query ->
                viewModel.onAction(TrackContract.UiAction.ArtistQueryChanged(query))
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Artist name") },
            singleLine = true
        )
        OutlinedTextField(
            value = uiState.trackQuery,
            onValueChange = { query ->
                viewModel.onAction(TrackContract.UiAction.TrackQueryChanged(query))
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Track name") },
            singleLine = true
        )
        Button(
            onClick = { viewModel.onAction(TrackContract.UiAction.Search) },
            enabled = !uiState.isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Search tracks")
        }

        when {
            uiState.isLoading -> CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally))
            uiState.errorMessage != null -> Text(
                text = uiState.errorMessage.orEmpty(),
                color = MaterialTheme.colorScheme.error
            )
            uiState.hasSearched && uiState.tracks.isEmpty() -> Text("No tracks found.")
            else -> LazyColumn(
                contentPadding = PaddingValues(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(uiState.tracks, key = { it.id }) { track -> TrackCard(track) }
            }
        }
    }
}

@Composable
private fun TrackCard(track: Track) {
    Card(Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(track.name, style = MaterialTheme.typography.titleLarge)
            Text(track.artistName)
            if (track.albumName.isNotBlank()) Text("Album: ${track.albumName}")
            if (track.genre.isNotBlank()) Text(track.genre)
        }
    }
}
