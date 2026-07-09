package com.example.myapplication

import android.content.Context
import android.media.MediaPlayer

class MusicPlayerManager {

    var player: MediaPlayer? = null

    fun initialize(context: Context) {
        player = MediaPlayer.create(context, R.raw.music)
    }

    fun play() {
        player?.start()
    }
}