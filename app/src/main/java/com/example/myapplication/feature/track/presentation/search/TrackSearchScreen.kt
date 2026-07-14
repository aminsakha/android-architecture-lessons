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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.feature.track.domain.model.Track

@Composable
fun TrackSearchScreen(
    uiState: TrackSearchUiState,
    onArtistQueryChange: (String) -> Unit,
    onTrackQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Find a track", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(
            value = uiState.artistQuery,
            onValueChange = onArtistQueryChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Artist name") },
            singleLine = true
        )
        OutlinedTextField(
            value = uiState.trackQuery,
            onValueChange = onTrackQueryChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Track name") },
            singleLine = true
        )
        Button(
            onClick = onSearch,
            enabled = !uiState.isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Search tracks")
        }

        when {
            uiState.isLoading -> CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally))
            uiState.errorMessage != null -> Text(
                text = uiState.errorMessage,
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
