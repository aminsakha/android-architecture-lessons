package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.myapplication.feature.artist.presentation.history.ArtistHistoryViewModel
import com.example.myapplication.feature.artist.presentation.search.ArtistSearchViewModel
import com.example.myapplication.feature.track.presentation.history.TrackHistoryViewModel
import com.example.myapplication.feature.track.presentation.search.TrackSearchViewModel
import com.example.myapplication.presentation.MusicTabContainer
import com.example.myapplication.ui.theme.MyApplicationTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val artistSearchViewModel by viewModels<ArtistSearchViewModel>()
    private val artistHistoryViewModel by viewModels<ArtistHistoryViewModel>()
    private val trackSearchViewModel by viewModels<TrackSearchViewModel>()
    private val trackHistoryViewModel by viewModels<TrackHistoryViewModel>()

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
