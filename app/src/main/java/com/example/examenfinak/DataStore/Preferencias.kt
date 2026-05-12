package com.example.examenfinak.DataStore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "chuck_preferencias")

class AutorPreferencias(private val context: Context) {

    companion object {
        val AUTOR_KEY = stringPreferencesKey("autor")
    }

    val autorFlow: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[AUTOR_KEY] ?: "el mismisimo Chuck Norris"
    }

    suspend fun guardarAutor(autor: String) {
        context.dataStore.edit { preferences ->
            preferences[AUTOR_KEY] = autor
        }
    }
}