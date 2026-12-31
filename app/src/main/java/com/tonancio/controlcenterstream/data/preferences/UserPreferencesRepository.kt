package com.tonancio.controlcenterstream.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// 1. Delegado en Kotlin para crear una instancia única (Singleton) de DataStore
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

class UserPreferencesRepository (private val context: Context){
    // 2. Definimos las llaves únicas para guardar los datos
    companion object {
        private val SERVER_IP_KEY = stringPreferencesKey("server_ip")
        private val SERVER_OBS_IP_KEY = stringPreferencesKey("server_obs_ip")
    }


    // 3. Leer la IP como un Flow asíncrono (devuelve "192.168.1.10:5000" por defecto si no existe)
    val serverIp: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[SERVER_IP_KEY] ?: "192.168.1.10:5000"
    }

    // 4. Guardar la nueva IP en disco usando corrutinas (suspend fun)
    suspend fun saveServerIp(newIp: String) {
        context.dataStore.edit { preferences ->
            preferences[SERVER_IP_KEY] = newIp
        }
    }

    val serverIpOBS: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[SERVER_OBS_IP_KEY] ?: "192.168.1.10:4455"
    }

    suspend fun serverIpOBS(newIp:String) {
        context.dataStore.edit {
            preferences ->
            preferences[SERVER_OBS_IP_KEY] = newIp
        }
    }
}