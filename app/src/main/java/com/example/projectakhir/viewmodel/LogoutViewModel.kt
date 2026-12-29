package com.example.projectakhir.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectakhir.repositori.RepositoriDataUser
import com.example.projectakhir.repositori.TokenManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class LogoutUiState(
    val isLoading: Boolean = false,
    val isLogoutSuccess: Boolean = false,
    val warningMessage: String? = null
)

class LogoutViewModel(
    private val repositoriDataUser: RepositoriDataUser,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(LogoutUiState())
    val uiState: StateFlow<LogoutUiState> = _uiState.asStateFlow()

    fun logout() {
        viewModelScope.launch {
            _uiState.value = LogoutUiState(isLoading = true)

            try {
                val response = repositoriDataUser.postLogout()

                // Bersihkan sesi lokal meskipun respons server gagal.
                tokenManager.clearToken()

                if (response.isSuccessful) {
                    _uiState.value = LogoutUiState(
                        isLogoutSuccess = true
                    )
                } else {
                    _uiState.value = LogoutUiState(
                        isLogoutSuccess = true,
                        warningMessage =
                            "Sesi lokal dihapus, tetapi server gagal mencabut sesi."
                    )
                }

            } catch (e: Exception) {
                // Tetap keluarkan pengguna dari perangkat.
                tokenManager.clearToken()

                _uiState.value = LogoutUiState(
                    isLogoutSuccess = true,
                    warningMessage =
                        "Sesi lokal dihapus, tetapi server tidak dapat dihubungi."
                )
            }
        }
    }

    fun resetLogoutState() {
        _uiState.value = LogoutUiState()
    }
}
