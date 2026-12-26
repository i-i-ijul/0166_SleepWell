package com.example.projectakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.modeldata.DataRegister
import com.example.projectakhir.repositori.RepositoriDataUser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.json.JSONObject

data class RegisterUiState(
    val isLoading: Boolean = false,
    val isRegisterSuccess: Boolean = false,
    val hasError: Boolean = false,
    val errorMessage: String? = null
)

class RegisterViewModel(
    private val repositoriDataAccount: RepositoriDataUser
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

}