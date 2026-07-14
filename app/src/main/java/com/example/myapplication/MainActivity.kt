package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.myapplication.core.di.MusicViewModelFactory
import com.example.myapplication.feature.artist.presentation.history.ArtistHistoryViewModel
import com.example.myapplication.feature.artist.presentation.search.ArtistSearchViewModel
import com.example.myapplication.feature.track.presentation.history.TrackHistoryViewModel
import com.example.myapplication.feature.track.presentation.search.TrackSearchViewModel
import com.example.myapplication.presentation.MusicTabContainer
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    private val viewModelFactory by lazy {
        MusicViewModelFactory((application as MusicApplication).appContainer)
    }
    private val artistSearchViewModel by viewModels<ArtistSearchViewModel> { viewModelFactory }
    private val artistHistoryViewModel by viewModels<ArtistHistoryViewModel> { viewModelFactory }
    private val trackSearchViewModel by viewModels<TrackSearchViewModel> { viewModelFactory }
    private val trackHistoryViewModel by viewModels<TrackHistoryViewModel> { viewModelFactory }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MusicTabContainer(
                    artistSearchViewModel = artistSearchViewModel,
                    artistHistoryViewModel = artistHistoryViewModel,
                    trackSearchViewModel = trackSearchViewModel,
                    trackHistoryViewModel = trackHistoryViewModel
                )
            }
        }
    }
}
