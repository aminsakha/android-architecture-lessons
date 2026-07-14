package com.example.myapplication.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myapplication.feature.artist.presentation.history.ArtistHistoryScreen
import com.example.myapplication.feature.artist.presentation.history.ArtistHistoryViewModel
import com.example.myapplication.feature.artist.presentation.search.ArtistSearchScreen
import com.example.myapplication.feature.artist.presentation.search.ArtistSearchViewModel
import com.example.myapplication.feature.track.presentation.history.TrackHistoryScreen
import com.example.myapplication.feature.track.presentation.history.TrackHistoryViewModel
import com.example.myapplication.feature.track.presentation.search.TrackSearchScreen
import com.example.myapplication.feature.track.presentation.search.TrackSearchViewModel

private enum class MusicTab(val title: String) {
    ArtistSearch("Artists"),
    ArtistHistory("Artist history"),
    TrackSearch("Tracks"),
    TrackHistory("Track history")
}

@Composable
fun MusicTabContainer(
    artistSearchViewModel: ArtistSearchViewModel,
    artistHistoryViewModel: ArtistHistoryViewModel,
    trackSearchViewModel: TrackSearchViewModel,
    trackHistoryViewModel: TrackHistoryViewModel
) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val artistSearchState by artistSearchViewModel.uiState.collectAsStateWithLifecycle()
    val artistHistory by artistHistoryViewModel.history.collectAsStateWithLifecycle()
    val trackSearchState by trackSearchViewModel.uiState.collectAsStateWithLifecycle()
    val trackHistory by trackHistoryViewModel.history.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        Text(
            text = "Music Search",
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            style = MaterialTheme.typography.headlineMedium
        )
        PrimaryScrollableTabRow(selectedTabIndex = selectedTabIndex) {
            MusicTab.entries.forEachIndexed { index, tab ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { selectedTabIndex = index },
                    text = { Text(tab.title) }
                )
            }
        }

        when (MusicTab.entries[selectedTabIndex]) {
            MusicTab.ArtistSearch -> ArtistSearchScreen(
                uiState = artistSearchState,
                onQueryChange = artistSearchViewModel::onQueryChange,
                onSearch = artistSearchViewModel::search
            )
            MusicTab.ArtistHistory -> ArtistHistoryScreen(
                history = artistHistory,
                onClear = artistHistoryViewModel::clear
            )
            MusicTab.TrackSearch -> TrackSearchScreen(
                uiState = trackSearchState,
                onArtistQueryChange = trackSearchViewModel::onArtistQueryChange,
                onTrackQueryChange = trackSearchViewModel::onTrackQueryChange,
                onSearch = trackSearchViewModel::search
            )
            MusicTab.TrackHistory -> TrackHistoryScreen(
                history = trackHistory,
                onClear = trackHistoryViewModel::clear
            )
        }
    }
}
