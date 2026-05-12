package com.example.examenfinak.Network

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class JokeViewModel : ViewModel() {
    var joke by mutableStateOf("")
    var idJoke by mutableStateOf("")
    var iconUrl by mutableStateOf("")
    var isLoading by mutableStateOf(false)
}