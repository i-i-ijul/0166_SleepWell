package com.example.sleepwell.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

abstract class BaseViewModel : ViewModel() {
    var msg by mutableStateOf<String?>(null)

    protected fun <T> exec(f: suspend () -> Result<T>, ok: (T) -> Unit) {
        viewModelScope.launch { f().onSuccess(ok).onFailure { msg = it.message } }
    }
}