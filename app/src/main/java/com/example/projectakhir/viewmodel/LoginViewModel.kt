
package com.example.projectakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.modeldata.LoginRequest
import com.example.projectakhir.repositori.RepositoriDataUser
import com.example.projectakhir.repositori.TokenManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class LoginUiState(
    val isLoading: Boolean = false,
    val isLoginSuccess: Boolean = false,
    val hasError: Boolean = false,
    val role: String? = null,
    val errorMessage: String? = null
)

class LoginViewModel(
    private val repositoriDataUser: RepositoriDataUser,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = LoginUiState(isLoading = true)

            try {
                val response = repositoriDataUser.postLogin(
                    LoginRequest(
                        email = email,
                        password = password
                    )
                )

                if (response.isSuccessful) {
                    val loginResponse = response.body()

                    if (loginResponse != null) {
                        tokenManager.saveTokens(
                            token = loginResponse.token,
                            refreshToken = loginResponse.refreshToken
                        )
                        tokenManager.saveUser(loginResponse.user)

                        _uiState.value = LoginUiState(
                            isLoginSuccess = true,
                            role = loginResponse.user.role
                        )
                    } else {
                        _uiState.value = LoginUiState(
                            hasError = true,
                            errorMessage = "Respons login kosong."
                        )
                    }
                } else {
                    _uiState.value = LoginUiState(
                        hasError = true,
                        errorMessage = "Login gagal. Periksa email dan password."
                    )
                }

            } catch (e: Exception) {
                _uiState.value = LoginUiState(
                    hasError = true,
                    errorMessage = e.message
                        ?: "Terjadi kesalahan saat login."
                )
            }
        }
    }

    fun resetLoginState() {
        _uiState.value = LoginUiState()
    }
}
