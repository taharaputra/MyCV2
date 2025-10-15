package com.filkom.mycv2.data

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore("user_prefs")

data class User(
    val nim: String,
    val nama: String,
    val email: String,
    val alamat: String,
    val password: String
)

class UserPreferences(private val context: Context) {
    companion object {
        private val NIM_KEY = stringPreferencesKey("nim")
        private val NAMA_KEY = stringPreferencesKey("nama")
        private val EMAIL_KEY = stringPreferencesKey("email")
        private val ALAMAT_KEY = stringPreferencesKey("alamat")
        private val PASSWORD_KEY = stringPreferencesKey("password")
    }

    suspend fun saveUser(user: User) {
        context.dataStore.edit {
            it[NIM_KEY] = user.nim
            it[NAMA_KEY] = user.nama
            it[EMAIL_KEY] = user.email
            it[ALAMAT_KEY] = user.alamat
            it[PASSWORD_KEY] = user.password
        }
    }

    suspend fun getUser(): User? {
        val prefs = context.dataStore.data.first()
        val nim = prefs[NIM_KEY] ?: return null
        val nama = prefs[NAMA_KEY] ?: ""
        val email = prefs[EMAIL_KEY] ?: ""
        val alamat = prefs[ALAMAT_KEY] ?: ""
        val password = prefs[PASSWORD_KEY] ?: ""
        return User(nim, nama, email, alamat, password)
    }

    suspend fun clear() {
        context.dataStore.edit { it.clear() }
    }
}
