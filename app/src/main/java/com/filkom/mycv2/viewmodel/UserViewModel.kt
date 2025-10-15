package com.filkom.mycv2.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.filkom.mycv2.data.User
import com.filkom.mycv2.data.UserPreferences
import kotlinx.coroutines.launch

class UserViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = UserPreferences(application)
    var currentUser: User? = null
        private set

    fun register(user: User, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            prefs.saveUser(user)
            currentUser = user
            onSuccess()
        }
    }

    fun login(nim: String, password: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            val saved = prefs.getUser()
            if (saved != null && saved.nim == nim && saved.password == password) {
                currentUser = saved
                onSuccess()
            } else {
                onError("NIM atau Password salah!")
            }
        }
    }
}
