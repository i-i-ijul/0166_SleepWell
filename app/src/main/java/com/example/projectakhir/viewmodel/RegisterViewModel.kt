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

    fun register(username: String, email: String, password: String) {

        viewModelScope.launch {

            _uiState.value = RegisterUiState(isLoading = true)

            try {

                val dataRegister = DataRegister(
                    nama = username.trim(),
                    email = email.trim(),
                    password = password
                )

                val response =
                    repositoriDataAccount.postRegister(dataRegister)

                if (response.isSuccessful) {

                    _uiState.value = RegisterUiState(
                        isRegisterSuccess = true
                    )

                } else {

                    val errorBody = response.errorBody()?.string()

                    val pesanBackend = try {
                        JSONObject(errorBody ?: "")
                            .optString("message")
                            .takeIf { it.isNotBlank() }
                    } catch (e: Exception) {
                        null
                    }

                    android.util.Log.e(
                        "REGISTER_ERROR",
                        "HTTP ${response.code()} | $errorBody"
                    )

                    _uiState.value = RegisterUiState(
                        hasError = true,
                        errorMessage = pesanBackend
                            ?: "Registrasi gagal. Kode: ${response.code()}"
                    )
                }

            } catch (e: Exception) {

                android.util.Log.e(
                    "REGISTER_ERROR",
                    "Exception saat registrasi",
                    e
                )

                _uiState.value = RegisterUiState(
                    hasError = true,
                    errorMessage = e.message
                        ?: "Terjadi kesalahan saat registrasi."
                )
            }
        }
    }

    fun resetRegisterState() {
        _uiState.value = RegisterUiState()
    }
}