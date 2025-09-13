package com.upn.movil3431.models

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database

import com.upn.movil3431.entities.Music

class MusicViewModel : ViewModel() {

    val musics = mutableStateListOf<Music>()
    var isLoading by mutableStateOf(false)

    private val database = Firebase.database
    private val myRef = database.getReference("musics")

    fun loadMusics() {
        isLoading = true
        Log.d("Firebase", "Iniciando carga de musics...")

        myRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                musics.clear()
                Log.d("Firebase", "Snapshot children count: ${snapshot.childrenCount}") // <- aquí ves cuántos elementos llegan

                for (item in snapshot.children) {
                    Log.d("Firebase", "Item key: ${item.key}, value: ${item.value}") // <- aquí ves cada elemento
                    val music = item.getValue(Music::class.java)
                    if (music != null) {
                        musics.add(music)
                        Log.d("Firebase", "Music agregada: $music")
                    } else {
                        Log.w("Firebase", "Music nula en item: ${item.key}")
                    }
                }

                isLoading = false
                Log.d("Firebase", "Carga completada, total musics: ${musics.size}")
            }

            override fun onCancelled(error: DatabaseError) {
                isLoading = false
                Log.e("Firebase", "Error al cargar: ${error.message}")
            }
        })
    }

}
