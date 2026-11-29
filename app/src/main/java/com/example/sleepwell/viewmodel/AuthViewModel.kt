package com.example.sleepwell.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sleepwell.data.AuthRepository
import kotlinx.coroutines.launch

class AuthViewModel(private val repo: AuthRepository) : ViewModel() {
    var loading by mutableStateOf(false)
    var error by mutableStateOf<String?>(null)
    var info by mutableStateOf<String?>(null)

    fun login(email: String, pw: String, ok: () -> Unit) = go { repo.login(email, pw).onSuccess { ok() } }
    fun register(nama: String, email: String, pw: String, ok: () -> Unit) = go {
        repo.register(nama, email, pw).onSuccess { info = "Registrasi berhasil, silakan login"; ok() }
    }
    private fun go(f: suspend () -> Result<Any>) = viewModelScope.launch {
        loading = true; error = null; info = null
        f().onFailure { error = it.message }; loading = false
    }
}
