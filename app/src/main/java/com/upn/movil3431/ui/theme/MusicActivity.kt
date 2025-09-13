package com.upn.movil3431.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import com.upn.movil3431.models.MusicViewModel

class MusicActivity : ComponentActivity() {
    private val viewModel: MusicViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔹 Cargar datos de Firebase
        viewModel.loadMusics()

        setContent {
            val musics = viewModel.musics

            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                LazyColumn(
                    contentPadding = innerPadding,
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(musics) { music ->
                        Text("${music.name} - ${music.artista}")
                    }
                }
            }
        }
    }
}




